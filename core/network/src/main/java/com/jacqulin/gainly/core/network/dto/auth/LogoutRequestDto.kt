package com.jacqulin.gainly.core.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
internal data class LogoutRequestDto(
    val refreshToken: String
)
