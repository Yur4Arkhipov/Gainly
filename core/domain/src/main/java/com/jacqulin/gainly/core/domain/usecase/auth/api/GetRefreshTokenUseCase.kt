package com.jacqulin.gainly.core.domain.usecase.auth.api

interface GetRefreshTokenUseCase {
    suspend operator fun invoke(): String?
}
