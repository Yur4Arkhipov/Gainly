package com.jacqulin.gainly.core.network.dto.avatar

import kotlinx.serialization.Serializable

@Serializable
data class AvatarsResponse(
    val avatars: Map<String, String>
)
