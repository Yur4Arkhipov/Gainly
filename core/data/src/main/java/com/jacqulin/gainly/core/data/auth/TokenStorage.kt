package com.jacqulin.gainly.core.data.auth

import com.jacqulin.gainly.core.model.AuthData
import kotlinx.coroutines.flow.Flow

interface TokenStorage {
    val tokens: Flow<AuthData?>
    suspend fun saveTokens(data: AuthData)
    suspend fun clearTokens()
}
