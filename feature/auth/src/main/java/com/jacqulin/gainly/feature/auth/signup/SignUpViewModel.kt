package com.jacqulin.gainly.feature.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jacqulin.gainly.core.domain.usecase.auth.api.SaveTokensUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SendCodeToEmailUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignUpUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.VerifyCodeUseCase
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.ErrorContext
import com.jacqulin.gainly.core.util.errors.ErrorUiMapper
import com.jacqulin.gainly.feature.auth.signup.model.SignUpUiState
import com.jacqulin.gainly.feature.auth.signup.otp.OtpAction
import com.jacqulin.gainly.feature.auth.signup.otp.OtpState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase,
    private val saveTokensUseCase: SaveTokensUseCase,
    private val sendCodeToEmailUseCase: SendCodeToEmailUseCase,
    private val verifyCodeUseCase: VerifyCodeUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    private val _effects = Channel<SignUpEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onOtpDismiss() {
        _uiState.update {
            it.copy(isOtpVisible = false)
        }
    }

    fun onOtpAction(action: OtpAction) {
        when (action) {
            is OtpAction.OnEnterNumber -> {
                enterNumber(action.number, action.index)
            }
            is OtpAction.OnChangeFieldFocused -> {
                _uiState.update { state ->
                    state.copy(
                        otpState = state.otpState.copy(
                            focusedIndex = action.index
                        )
                    )
                }
            }
            OtpAction.OnKeyboardBack -> {
                _uiState.update { state ->
                    val otp = state.otpState
                    val previousIndex = getPreviousFocusedIndex(otp.focusedIndex)

                    state.copy(
                        otpState = otp.copy(
                            code = otp.code.mapIndexed { index, number ->
                                if (index == previousIndex) null else number
                            },
                            focusedIndex = previousIndex
                        )
                    )
                }
            }
        }
    }

    private fun enterNumber(number: Int?, index: Int) {
        val currentState = _uiState.value
        val otp = currentState.otpState

        val newCode = otp.code.mapIndexed { currentIndex, currentNumber ->
            if (currentIndex == index) number else currentNumber
        }

        val wasNumberRemoved = number == null
        val allFilled = newCode.none { it == null }

        val newFocusedIndex = if (
            wasNumberRemoved || otp.code.getOrNull(index) != null
        ) {
            otp.focusedIndex
        } else {
            getNextFocusedTextFieldIndex(
                currentCode = newCode,
                currentFocusedIndex = otp.focusedIndex
            )
        }

        _uiState.update {
            it.copy(
                otpState = otp.copy(
                    code = newCode,
                    focusedIndex = newFocusedIndex
                )
            )
        }

        if (allFilled) {
            val enteredCode = newCode.joinToString("") { it.toString() }
            verifyCode(enteredCode)
        }
    }

    private fun getPreviousFocusedIndex(currentIndex: Int?): Int? {
        return currentIndex?.minus(1)?.coerceAtLeast(0)
    }

    private fun getNextFocusedTextFieldIndex(
        currentCode: List<Int?>,
        currentFocusedIndex: Int?
    ): Int? {
        if (currentFocusedIndex == null) return null

        if (currentFocusedIndex == currentCode.lastIndex) {
            return currentFocusedIndex
        }

        return getFirstEmptyFieldIndexAfterFocusedIndex(
            code = currentCode,
            currentFocusedIndex = currentFocusedIndex
        )
    }

    private fun getFirstEmptyFieldIndexAfterFocusedIndex(
        code: List<Int?>,
        currentFocusedIndex: Int
    ): Int {
        for (index in code.indices) {
            if (index <= currentFocusedIndex) continue

            if (code[index] == null) {
                return index
            }
        }

        return currentFocusedIndex
    }

    fun sendCodeToEmail() {
        val state = _uiState.value

        if (!state.isFormValid || state.isSendingCode) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(isSendingCode = true)
            }

            when (val result = sendCodeToEmailUseCase(state.email)) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            isSendingCode = false,
                            isOtpVisible = true,
                            otpState = OtpState()
                        )
                    }
                }

                is Result.Error -> {
                    _uiState.update {
                        it.copy(isSendingCode = false)
                    }

                    val message = ErrorUiMapper.toMessage(
                        error = result.error,
                        context = ErrorContext.SEND_CODE
                    )

                    _effects.send(SignUpEffect.ShowSnackbar(message))
                }
            }
        }
    }

    fun verifyCode(code: String) {
        val state = _uiState.value

        if (state.isVerifyingCode || state.isSigningUp) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isVerifyingCode = true,
                    otpState = it.otpState.copy(isValid = false)
                )
            }

            when (val result = verifyCodeUseCase(state.email, code.toInt())) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            isVerifyingCode = false,
                            otpState = it.otpState.copy(isValid = true)
                        )
                    }

                    signUp()
                }

                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isVerifyingCode = false,
                            otpState = it.otpState.copy(isValid = false)
                        )
                    }

                    val message = ErrorUiMapper.toMessage(
                        error = result.error,
                        context = ErrorContext.VERIFY_CODE
                    )

                    _effects.send(SignUpEffect.ShowSnackbar(message))
                }
            }
        }
    }

    private suspend fun signUp() {
        val state = _uiState.value

        _uiState.update {
            it.copy(isSigningUp = true)
        }

        when (val result = signUpUseCase(state.email, state.password)) {
            is Result.Success -> {
                saveTokensUseCase(result.data)

                _uiState.update {
                    it.copy(
                        isSigningUp = false,
                        isOtpVisible = false
                    )
                }
            }

            is Result.Error -> {
                _uiState.update {
                    it.copy(isSigningUp = false)
                }

                val message = ErrorUiMapper.toMessage(result.error)

                _effects.send(SignUpEffect.ShowSnackbar(message))
            }
        }
    }
}