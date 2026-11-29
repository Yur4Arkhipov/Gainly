package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInTelegramUseCase
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import javax.inject.Inject

internal class SignInTelegramUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : SignInTelegramUseCase {

    override suspend fun invoke(json: String): Result<AuthData, AppError> {
        return authRepository.signInTelegram(json)
    }
}
