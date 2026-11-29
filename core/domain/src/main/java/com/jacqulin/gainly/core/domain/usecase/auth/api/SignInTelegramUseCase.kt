package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface SignInTelegramUseCase {
    suspend operator fun invoke(json: String): Result<AuthData, AppError>
}
