package com.jacqulin.gainly.core.data.repository.impl

import com.jacqulin.gainly.core.data.repository.api.AvatarRepository
import com.jacqulin.gainly.core.network.source.api.AvatarNetworkDataSource
import javax.inject.Inject

internal class AvatarRepositoryImpl @Inject constructor(
    val network: AvatarNetworkDataSource
): AvatarRepository {

    override suspend fun getAvatar(accessToken: String, username: String): String {
        return network.getAvatar(accessToken, username)
    }

    override suspend fun getAvatars(usernames: List<String>): Map<String, String> {
        return network.getAvatars(usernames)
    }
}
