package com.jacqulin.gainly.core.data.usecase.auth

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.SignUpUseCase
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import jakarta.inject.Inject

class SignUpUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : SignUpUseCase {

    override suspend fun invoke(
        email: String,
        password: String
    ): Result<AuthData, AppError> {
        return authRepository.signUp(email, password)
    }
}
