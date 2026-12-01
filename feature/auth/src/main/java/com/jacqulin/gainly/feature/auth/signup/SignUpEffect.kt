package com.jacqulin.gainly.feature.auth.signup

sealed interface SignUpEffect {

    data class ShowSnackbar(val message: String) : SignUpEffect

}
