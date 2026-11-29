package com.jacqulin.gainly.core.data.usecase.auth

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.domain.usecase.auth.SaveTokensUseCase
import com.jacqulin.gainly.core.model.AuthData
import jakarta.inject.Inject

class SaveTokensUseCaseImpl @Inject constructor(
    private val tokenStorage: TokenStorage
) : SaveTokensUseCase {

    override suspend fun invoke(data: AuthData) {
        tokenStorage.saveTokens(data)
    }
}
