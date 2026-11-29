package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface SendCodeToEmailUseCase {
    suspend operator fun invoke(email: String): Result<Unit, AppError>
}
