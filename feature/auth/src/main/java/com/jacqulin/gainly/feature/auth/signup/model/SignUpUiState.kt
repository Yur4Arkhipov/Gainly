package com.jacqulin.gainly.feature.auth.signup.model

import com.jacqulin.gainly.feature.auth.signup.otp.OtpState

data class SignUpUiState(
    val email: String = "",
    val password: String = "",

    val isSendingCode: Boolean = false,
    val isVerifyingCode: Boolean = false,
    val isSigningUp: Boolean = false,

    val isOtpVisible: Boolean = false,
    val otpState: OtpState = OtpState(),
) {
    val isEmailValid: Boolean
        get() = isValidEmail(email)

    val isPasswordValid: Boolean
        get() = isValidPassword(password)

    val isFormValid: Boolean
        get() = isEmailValid && isPasswordValid
}

private fun isValidEmail(email: String): Boolean {
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    return email.matches(emailRegex.toRegex()) && email.isNotEmpty()
}

private fun isValidPassword(password: String): Boolean {
    val passwordPattern = Regex("^[a-zA-Zа-яА-Я0-9]{6,}$")
    return password.matches(passwordPattern) && password.isNotEmpty()
}
