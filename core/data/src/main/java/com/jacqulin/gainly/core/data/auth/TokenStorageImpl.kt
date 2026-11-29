package com.jacqulin.gainly.core.data.auth

import com.jacqulin.gainly.core.datastore.AuthTokensDataStore
import com.jacqulin.gainly.core.model.AuthData
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class TokenStorageImpl @Inject constructor(
    private val tokenDataStore: AuthTokensDataStore,
) : TokenStorage {

    override val tokens: Flow<AuthData> =
        tokenDataStore.authTokensFlow.map { (access, refresh) ->
            AuthData(access, refresh)
        }

    override suspend fun saveTokens(data: AuthData) {
        tokenDataStore.saveAuthTokens(data)
    }

    override suspend fun clearTokens() {
        tokenDataStore.clearAuthTokens()
    }
}
