package com.jacqulin.gainly.core.network.source.impl

import com.jacqulin.gainly.core.network.dto.avatar.AvatarsRequestDto
import com.jacqulin.gainly.core.network.service.AvatarApiService
import com.jacqulin.gainly.core.network.source.api.AvatarNetworkDataSource

internal class AvatarNetworkDataSourceImpl(
    private val api: AvatarApiService
) : AvatarNetworkDataSource {

    override suspend fun getAvatar(
        accessToken: String,
        username: String
    ): String {
        val response = api.getAvatar("Bearer $accessToken", username)
        return response.url
    }

    override suspend fun getAvatars(usernames: List<String>): Map<String, String> {
        if (usernames.isEmpty()) return emptyMap()
        return try {
            api.getAvatars(AvatarsRequestDto(usernames))
        } catch (_: Exception) {
            emptyMap()
        }
    }
}
