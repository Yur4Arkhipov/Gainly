package com.jacqulin.gainly.core.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
internal data class GoogleSignInRequestDto(
    val googleIdToken: String
)
