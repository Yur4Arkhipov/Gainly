package com.jacqulin.gainly.core.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
internal data class AuthRequestDto(
    val email: String,
    val password: String
)
