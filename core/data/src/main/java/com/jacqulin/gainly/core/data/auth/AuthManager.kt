package com.jacqulin.gainly.core.data.auth

import android.util.Log
import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.auth.AuthState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

/**
 * The class is designed to obtain an authorization state
 */
@Singleton
class AuthManager @Inject constructor(
    private val tokenStorage: TokenStorage,
    private val tokenValidator: TokenValidator,
    private val repository: AuthRepository
) {

    /**
     *  Maplatest is used because only the latest changes have weight
     *
     *  In StateIn - Flow transforms into StateFlow, it works after subscribers leaving for 5s
     *  SupervisorJob for future if you need ro run more one coroutine
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    val authState: StateFlow<AuthState> = tokenStorage.tokens
        .mapLatest { tokens ->
            when {
                tokens == null -> {
                    Log.d("AuthManager", "No tokens found -> Unauthorized")
                    AuthState.Unauthorized
                }
                tokenValidator.isAccessTokenValid(tokens.accessToken) -> {
                    Log.d("AuthManager", "Access token valid -> Authorized")
                    Log.d("AuthManager", "Access token ${tokens.accessToken}")
                    AuthState.Authorized
                }
                else -> {
                    try {
                        Log.d("AuthManager", "Access token expired -> Refreshing token...")
                        when (val result = repository.refreshToken(tokens.refreshToken)) {
                            is Result.Success -> {
                                tokenStorage.saveTokens(result.data)
                                Log.d("AuthManager", "Token refreshed successfully -> Authorized")
                                AuthState.Authorized
                            }

                            is Result.Error -> {
                                Log.d("AuthManager", "Token refreshing failure -> Unauthorized")
                                AuthState.Unauthorized
                            }
                        }
                    } catch (e: Exception) {
                        Log.e("AuthManager", "Token refresh failed -> Unauthorized", e)
                        tokenStorage.clearTokens()
                        AuthState.Unauthorized
                    }
                }
            }
        }
        .stateIn(
            scope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AuthState.Loading
        )
}
