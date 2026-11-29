package com.jacqulin.gainly.core.network.dto.friends

import com.jacqulin.gainly.core.model.PendingUser
import kotlinx.serialization.Serializable

@Serializable
internal data class PendingUserDto(
    val friendshipId: String,
    val fromUserId: String,
    val fromUsername: String
)

internal fun PendingUserDto.toDomain(): PendingUser {
    return PendingUser(
        friendshipId = this.friendshipId,
        fromUsername = this.fromUsername,
        fromUserId = this.fromUserId
    )
}
