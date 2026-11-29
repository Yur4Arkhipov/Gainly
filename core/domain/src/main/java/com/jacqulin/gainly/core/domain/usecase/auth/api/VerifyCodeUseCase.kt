package com.jacqulin.gainly.core.domain.usecase.auth.api

import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface VerifyCodeUseCase {
    suspend operator fun invoke(email: String, code: Int): Result<Unit, AppError>
}
