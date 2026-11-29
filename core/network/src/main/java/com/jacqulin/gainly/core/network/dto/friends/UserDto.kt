package com.jacqulin.gainly.core.network.dto.friends

import kotlinx.serialization.Serializable

@Serializable
internal data class UserDto(
    val id: String,
    val username: String,
    val registrationDate: String
)
