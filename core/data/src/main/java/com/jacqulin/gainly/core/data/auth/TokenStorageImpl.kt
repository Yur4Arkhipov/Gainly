package com.jacqulin.gainly.core.data.auth

import com.jacqulin.gainly.core.datastore.AuthTokenDataStore
import com.jacqulin.gainly.core.model.AuthData
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class TokenStorageImpl @Inject constructor(
    private val tokenDataStore: AuthTokenDataStore,
) : TokenStorage {

    override val tokens: Flow<AuthData?> = combine(
        tokenDataStore.accessTokenFlow,
        tokenDataStore.refreshTokenFlow,
    ) { access, refresh->
        if (access == null || refresh == null) null
        else AuthData(access, refresh)
    }
    override suspend fun saveTokens(data: AuthData) {
        tokenDataStore.saveTokens(data)
    }

    override suspend fun clearTokens() {
        tokenDataStore.clearTokens()
    }
}
