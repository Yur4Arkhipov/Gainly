package com.jacquin.gainly.feature.profile.presentation.model.accountsettings

sealed interface AccountSettingsEffect {

    data object NavigateBack : AccountSettingsEffect

    data class ShowSnackbar(val message: String) : AccountSettingsEffect

}
