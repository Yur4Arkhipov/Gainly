package com.jacquin.gainly.feature.profile.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsEffect
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsEvent
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsUiState
import com.jacqulin.gainly.core.domain.usecase.profile.ChangeUsernameUseCase
import com.jacqulin.gainly.core.domain.usecase.profile.GetUserProfileInfoUseCase
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.ErrorUiMapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountSettingsViewModel @Inject constructor(
    private val getUserProfileInfoUseCase: GetUserProfileInfoUseCase,
    private val changeUsernameUseCase: ChangeUsernameUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(AccountSettingsUiState())
    val uiState = _uiState.asStateFlow()

    private val _effects = Channel<AccountSettingsEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    init {
        loadUserProfile()
    }

    fun onEvent(event: AccountSettingsEvent) {
        when (event) {
            is AccountSettingsEvent.OnBackClicked -> {
                viewModelScope.launch {
                    _effects.send(AccountSettingsEffect.NavigateBack)
                }
            }

            is AccountSettingsEvent.OnUsernameChanged -> {
                _uiState.update { it.copy(newUsername = event.newUsername) }
            }

            is AccountSettingsEvent.OnSaveNewUsernameClicked -> {
                if (_uiState.value.canSaveUsername) {
                    changeUsername(event.newUsername)
                }
            }
        }
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            when (val result = getUserProfileInfoUseCase()) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(username = result.data.nickname)
                    }
                }

                is Result.Error -> {
                    val message = ErrorUiMapper.toMessage(result.error)
                    _effects.send(AccountSettingsEffect.ShowSnackbar(message))
                }
            }
        }
    }

    private fun changeUsername(newUsername: String) {
        viewModelScope.launch {
            when (val result = changeUsernameUseCase(newUsername)) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            username = newUsername,
                            newUsername = ""
                        )
                    }

                    _effects.send(
                        AccountSettingsEffect.ShowSnackbar(
                            "Username changed successfully"
                        )
                    )
                }
                is Result.Error -> {
                    val message = ErrorUiMapper.toMessage(result.error)
                    _effects.send(
                        AccountSettingsEffect.ShowSnackbar(message)
                    )
                }
            }
        }
    }
}
