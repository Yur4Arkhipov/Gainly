package com.jacqulin.gainly.core.network.dto.avatar

import kotlinx.serialization.Serializable

@Serializable
internal data class AvatarsRequestDto(
    val usernames: List<String>
)
