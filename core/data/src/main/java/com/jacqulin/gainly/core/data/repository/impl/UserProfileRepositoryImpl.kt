package com.jacqulin.gainly.core.data.repository.impl

import com.jacqulin.gainly.core.data.repository.api.UserProfileRepository
import com.jacqulin.gainly.core.model.UserProfile
import com.jacqulin.gainly.core.network.source.api.ProfileNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

internal class UserProfileRepositoryImpl(
    private val network: ProfileNetworkDataSource,
): UserProfileRepository {

    override suspend fun getUserInfo(accessToken: String): Result<UserProfile, AppError> {
        return network.getUserInfo(accessToken)
    }

    override suspend fun changeUsername(
        accessToken: String,
        newUsername: String
    ): Result<Unit, AppError> {
        return network.changeUsername(accessToken, newUsername)
    }

    override suspend fun deleteUser(
        accessToken: String,
        email: String
    ): Result<Unit, AppError> {
        return network.deleteUser(accessToken, email)
    }
}
