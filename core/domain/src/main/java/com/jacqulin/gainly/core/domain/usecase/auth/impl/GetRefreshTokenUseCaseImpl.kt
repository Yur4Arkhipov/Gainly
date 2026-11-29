package com.jacqulin.gainly.core.domain.usecase.auth.impl

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.domain.usecase.auth.api.GetRefreshTokenUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

internal class GetRefreshTokenUseCaseImpl @Inject constructor(
    private val tokenStorage: TokenStorage
) : GetRefreshTokenUseCase {

    override suspend fun invoke(): String? {
        val token = tokenStorage.tokens.firstOrNull()?.refreshToken
        return token
    }
}
