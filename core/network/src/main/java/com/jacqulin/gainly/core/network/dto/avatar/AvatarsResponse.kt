package com.jacqulin.gainly.core.network.dto.avatar

import kotlinx.serialization.Serializable

@Serializable
internal data class AvatarsResponse(
    val avatars: Map<String, String>
)
