package com.jacqulin.gainly.core.domain.usecase.auth.api

import android.app.Activity
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface GetGoogleIdTokenUseCase {
    suspend operator fun invoke(activity: Activity): Result<String, AppError>
}
