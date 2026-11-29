package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface LogoutUseCase {
    suspend operator fun invoke(): Result<Unit, AppError>
}
