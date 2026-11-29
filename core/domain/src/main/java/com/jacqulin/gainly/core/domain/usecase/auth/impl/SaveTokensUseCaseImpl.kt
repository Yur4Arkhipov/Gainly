package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.domain.usecase.auth.api.SaveTokensUseCase
import com.jacqulin.gainly.core.model.AuthData
import jakarta.inject.Inject

internal class SaveTokensUseCaseImpl @Inject constructor(
    private val tokenStorage: TokenStorage
) : SaveTokensUseCase {

    override suspend fun invoke(data: AuthData) {
        tokenStorage.saveTokens(data)
    }
}
