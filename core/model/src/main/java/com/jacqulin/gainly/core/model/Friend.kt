package com.jacqulin.gainly.core.model

data class Friend(
    val userId: String,
    val username: String,
    val registrationDate: String,
    val avatarUrl: String? = null
)
