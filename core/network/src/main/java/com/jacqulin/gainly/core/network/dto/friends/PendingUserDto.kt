package com.jacqulin.gainly.core.network.dto.friends

import kotlinx.serialization.Serializable

@Serializable
data class PendingUserDto(
    val friendshipId: String,
    val fromUserId: String,
    val fromUsername: String
)