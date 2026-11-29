package com.jacqulin.gainly.core.network.dto.friends

import com.jacqulin.gainly.core.model.User
import kotlinx.serialization.Serializable

@Serializable
internal data class UserDto(
    val id: String,
    val username: String,
    val registrationDate: String
)

internal fun UserDto.toDomain(): User {
    return User(
        userId = this.id,
        username = this.username,
        registrationDate = this.registrationDate
    )
}
