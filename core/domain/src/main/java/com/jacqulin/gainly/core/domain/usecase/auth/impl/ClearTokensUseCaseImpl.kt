package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.domain.usecase.auth.api.ClearTokensUseCase
import jakarta.inject.Inject

internal class ClearTokensUseCaseImpl @Inject constructor(
    private val tokenStorage: TokenStorage
) : ClearTokensUseCase {

    override suspend fun invoke() {
        tokenStorage.clearTokens()
    }
}
