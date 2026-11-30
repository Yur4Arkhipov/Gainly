package com.jacqulin.gainly.core.network.source.api

import com.jacqulin.gainly.core.model.UserProfile
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface ProfileNetworkDataSource {

    suspend fun changeUsername(
        accessToken: String,
        newUsername: String
    ): Result<Unit, AppError>

    suspend fun getUserInfo(
        accessToken: String
    ): Result<UserProfile, AppError>

    suspend fun deleteUser(
        accessToken: String,
        email: String
    ): Result<Unit, AppError>
}