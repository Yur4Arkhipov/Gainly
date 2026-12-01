package com.jacquin.gainly.feature.profile.presentation.model.accountsettings

data class AccountSettingsUiState(
    val username: String = "",
    val email: String = "",
    val newUsername: String = ""
) {
    val isUsernameValid: Boolean
        get() = newUsername.matches(USERNAME_REGEX)

    val usernameError: String?
        get() = if (newUsername.isNotEmpty() && !isUsernameValid) {
            "Username может содержать только буквы, цифры и подчёркивания (от 3 до 20 символов)"
        } else {
            null
        }

    val canSaveUsername: Boolean
        get() = isUsernameValid && newUsername != username

    companion object {
        private val USERNAME_REGEX = Regex("""^[\p{L}\p{N}_]{3,20}$""")
    }
}