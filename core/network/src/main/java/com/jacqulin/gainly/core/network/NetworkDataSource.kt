package com.jacqulin.gainly.core.network

import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface NetworkDataSource {

    suspend fun changeUsername(
        accessToken: String,
        newUsername: String
    ): Result<Unit, AppError>
}
