package com.jacqulin.gainly.core.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenDto(
    val refreshToken: String
)