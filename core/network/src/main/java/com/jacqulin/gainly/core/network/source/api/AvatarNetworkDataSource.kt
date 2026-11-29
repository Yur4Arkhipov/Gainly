package com.jacqulin.gainly.core.network.source.api

interface AvatarNetworkDataSource {

    suspend fun getAvatar(
        accessToken: String,
        username: String
    ): String

    suspend fun getAvatars(
        usernames: List<String>
    ): Map<String, String>
}
