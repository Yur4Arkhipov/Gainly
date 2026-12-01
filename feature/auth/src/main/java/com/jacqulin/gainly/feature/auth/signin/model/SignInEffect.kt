package com.jacqulin.gainly.feature.auth.signin.model

sealed interface SignInEffect {

    data class ShowSnackbar(val message: String) : SignInEffect

}
