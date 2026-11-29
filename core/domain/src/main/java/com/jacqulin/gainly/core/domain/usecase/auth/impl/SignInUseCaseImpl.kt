package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInUseCase
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import jakarta.inject.Inject

internal class SignInUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : SignInUseCase {

    override suspend fun invoke(
        email: String,
        password: String
    ): Result<AuthData, AppError> {
        return authRepository.signIn(email, password)
    }
}
