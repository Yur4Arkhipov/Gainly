package com.jacqulin.gainly.core.data.auth

import com.jacqulin.gainly.core.util.auth.AuthState
import kotlinx.coroutines.flow.StateFlow

interface AuthManager {

    val authState: StateFlow<AuthState>
    suspend fun retrySessionCheck()
}
