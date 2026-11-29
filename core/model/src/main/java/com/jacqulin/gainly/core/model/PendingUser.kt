package com.jacqulin.gainly.core.model

data class PendingUser(
    val friendshipId: String,
    val fromUserId: String,
    val fromUsername: String
)
