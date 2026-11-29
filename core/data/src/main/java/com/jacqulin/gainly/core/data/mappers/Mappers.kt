package com.jacqulin.gainly.core.data.mappers

import com.jacqulin.gainly.core.data.local.entity.FriendEntity
import com.jacqulin.gainly.core.model.Friend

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
