package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.GetRefreshTokenUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.LogoutUseCase
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import javax.inject.Inject

internal class LogoutUseCaseImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val getRefreshTokenUseCase: GetRefreshTokenUseCase
) : LogoutUseCase {

    override suspend fun invoke(): Result<Unit, AppError> {
        val refreshToken = getRefreshTokenUseCase()
            ?: return Result.Error(AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND))

        return authRepository.logout(refreshToken)
    }
}
