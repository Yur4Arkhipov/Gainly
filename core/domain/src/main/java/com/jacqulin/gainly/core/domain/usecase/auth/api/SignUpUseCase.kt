package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface SignUpUseCase {
    suspend operator fun invoke(
        email: String,
        password: String
    ): Result<AuthData, AppError>
}
