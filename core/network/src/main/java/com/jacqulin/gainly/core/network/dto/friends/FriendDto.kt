package com.jacqulin.gainly.core.network.dto.friends

import com.jacqulin.gainly.core.model.Friend
import kotlinx.serialization.Serializable

@Serializable
internal data class FriendDto(
    val id: String,
    val username: String,
    val registrationDate: String
)

internal fun FriendDto.toDomain(): Friend {
    return Friend(
        userId = this.id,
        username = this.username,
        registrationDate = this.registrationDate
    )
}
