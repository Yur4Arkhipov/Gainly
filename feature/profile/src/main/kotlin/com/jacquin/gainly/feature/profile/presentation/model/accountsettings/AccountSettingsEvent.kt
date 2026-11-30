package com.jacquin.gainly.feature.profile.presentation.model.accountsettings

sealed interface AccountSettingsEvent {

    data object OnBackClicked : AccountSettingsEvent

    data class OnUsernameChanged(val newUsername: String) : AccountSettingsEvent

    data class OnSaveNewUsernameClicked(val newUsername: String) : AccountSettingsEvent

    data object OnDeleteAccountClicked : AccountSettingsEvent
}
