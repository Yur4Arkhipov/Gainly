package com.jacqulin.gainly.core.data.usecase.auth

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.SendCodeToEmailUseCase
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import javax.inject.Inject

class SendCodeToEmailUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : SendCodeToEmailUseCase {

    override suspend fun invoke(email: String): Result<Unit, AppError> {
        return authRepository.sendCodeToEmail(email)
    }
}
