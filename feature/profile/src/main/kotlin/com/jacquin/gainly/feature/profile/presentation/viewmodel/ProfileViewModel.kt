package com.jacquin.gainly.feature.profile.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jacquin.gainly.feature.profile.presentation.model.ProfileEffect
import com.jacquin.gainly.feature.profile.presentation.model.ProfileEvent
import com.jacquin.gainly.feature.profile.presentation.model.ProfileUiState
import com.jacqulin.gainly.core.domain.usecase.auth.api.ClearTokensUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.LogoutUseCase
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
class ProfileViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase,
    private val clearTokensUseCase: ClearTokensUseCase,
    private val getUserProfileInfoUseCase: GetUserProfileInfoUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    private val _effects = Channel<ProfileEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    init {
        loadUserProfile()
    }

    fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.SignOutClicked -> signOut()
            ProfileEvent.OnAccountSettingsClicked -> onAccountSettingsClicked()
        }
    }

    private fun signOut() {
        if (_uiState.value.isSigningOut) return
        _uiState.update { it.copy(isSigningOut = true, errorMessage = null) }
        viewModelScope.launch {
            when (val result = logoutUseCase()) {
                is Result.Success -> {
                    clearTokensUseCase()
                    _uiState.update { it.copy(isSigningOut = false) }
                    _effects.send(ProfileEffect.ShowMessage("Signed out successfully"))
                }
                is Result.Error -> {
                    clearTokensUseCase()
                    val message = ErrorUiMapper.toMessage(result.error)
                    _uiState.update { it.copy(isSigningOut = false, errorMessage = message) }
                    _effects.send(ProfileEffect.ShowMessage(message))
                }
            }
        }
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            when (val result = getUserProfileInfoUseCase()) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(username = result.data.nickname,)
                    }
                }

                is Result.Error -> {
                    val message = ErrorUiMapper.toMessage(result.error)

                    _uiState.update {
                        it.copy(
                            errorMessage = message
                        )
                    }

                    _effects.send(ProfileEffect.ShowMessage(message))
                }
            }
        }
    }

    private fun onAccountSettingsClicked() {
        viewModelScope.launch {
            _effects.send(ProfileEffect.NavigateToAccountSettings)
        }
    }
}
