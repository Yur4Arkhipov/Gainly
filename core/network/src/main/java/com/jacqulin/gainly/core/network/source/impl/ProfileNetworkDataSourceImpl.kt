package com.jacqulin.gainly.core.network.source.impl

import com.jacqulin.gainly.core.model.UserProfile
import com.jacqulin.gainly.core.network.dto.profile.ChangeUserNameRequestDto
import com.jacqulin.gainly.core.network.dto.profile.toDomain
import com.jacqulin.gainly.core.network.service.UserApiService
import com.jacqulin.gainly.core.network.source.api.ProfileNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.ErrorHandler
import javax.inject.Inject

internal class ProfileNetworkDataSourceImpl @Inject constructor(
    private val api: UserApiService
): ProfileNetworkDataSource {

    override suspend fun changeUsername(
        accessToken: String,
        newUsername: String
    ): Result<Unit, AppError> {
        return try {
            val request = ChangeUserNameRequestDto(newUsername)
            api.changeUsername(
                accessToken = accessToken,
                request = request
            )
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun getUserInfo(
        accessToken: String
    ): Result<UserProfile, AppError> {
        return try {
            val response = api.getAboutUserInfo(accessToken)
            Result.Success(response.toDomain())
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun deleteUser(
        accessToken: String,
        email: String
    ): Result<Unit, AppError> {
        return try {
            api.deleteUser(accessToken, email)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
            return Result.Error(AppError.Unknown)
        }
    }
}
