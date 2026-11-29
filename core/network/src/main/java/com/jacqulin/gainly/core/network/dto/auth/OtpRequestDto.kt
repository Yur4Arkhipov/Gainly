package com.jacqulin.gainly.core.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
internal data class OtpRequestDto(
    val email: String,
    val code: Int
)
