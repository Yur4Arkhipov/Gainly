package com.jacqulin.gainly.core.network.dto.avatar

import kotlinx.serialization.Serializable

@Serializable
data class AvatarsRequestDto(
    val usernames: List<String>
)
