package com.jacqulin.gainly.core.network

import com.jacqulin.gainly.core.network.dto.profile.ChangeUserNameRequestDto
import com.jacqulin.gainly.core.network.service.UserApiService
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.ErrorHandler
import javax.inject.Inject

class NetworkDataSourceImpl @Inject constructor(
    private val api: UserApiService
): NetworkDataSource {

    override suspend fun changeUsername(
        accessToken: String,
        newUsername: String
    ): Result<Unit, AppError> {
        return try {
            val request = ChangeUserNameRequestDto(newUsername)
            api.changeUsername(
                accessToken = "Bearer $accessToken",
                request = request
            )
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }
}
