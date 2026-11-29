package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInGoogleUseCase
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import jakarta.inject.Inject

internal class SignInGoogleUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : SignInGoogleUseCase {

    override suspend fun invoke(googleIdToken: String): Result<AuthData, AppError> {
        return authRepository.signInGoogle(googleIdToken)
    }
}
