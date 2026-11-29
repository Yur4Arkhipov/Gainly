package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface SignInGoogleUseCase {
    suspend operator fun invoke(googleIdToken: String): Result<AuthData, AppError>
}
