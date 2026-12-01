package com.jacqulin.gainly.core.data.repository.api

import com.jacqulin.gainly.core.model.UserProfile
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface UserProfileRepository {
    suspend fun getUserInfo(
        accessToken: String,
    ): Result<UserProfile, AppError>

    suspend fun changeUsername(
        accessToken: String,
        newUsername: String,
    ): Result<Unit, AppError>

    suspend fun deleteUser(
        accessToken: String,
        email: String,
    ): Result<Unit, AppError>
}
