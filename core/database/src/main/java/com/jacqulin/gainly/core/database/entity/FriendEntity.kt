package com.jacqulin.gainly.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.jacqulin.gainly.core.model.Friend

@Entity(tableName = "friends")
data class FriendEntity(
    @PrimaryKey
    val userId: String,
    val username: String,
    val registrationDate: String
)

fun FriendEntity.toDomain(): Friend {
    return Friend(
        userId = this.userId,
        username = this.username,
        registrationDate = this.registrationDate
    )
}

fun Friend.toEntity(): FriendEntity {
    return FriendEntity(
        userId = this.userId,
        username = this.username,
        registrationDate = this.registrationDate
    )
}
