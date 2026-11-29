package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.VerifyCodeUseCase
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import javax.inject.Inject

internal class VerifyCodeUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository
) : VerifyCodeUseCase {

    override suspend fun invoke(
        email: String,
        code: Int
    ): Result<Unit, AppError> {
        return authRepository.verifyCode(email, code)
    }
}
