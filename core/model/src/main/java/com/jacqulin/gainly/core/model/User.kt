package com.jacqulin.gainly.core.model

data class User(
    val userId: String,
    val username: String,
    val registrationDate: String,
    val isRequestSent: Boolean = false,
    val friendshipId: String = ""
)
