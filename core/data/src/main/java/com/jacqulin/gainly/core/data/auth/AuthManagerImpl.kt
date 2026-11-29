package com.jacqulin.gainly.core.data.auth

import android.util.Log
import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.auth.AuthState
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

/**
 * The class is designed to obtain an authorization state
 */
@Singleton
internal class AuthManagerImpl @Inject constructor(
    private val tokenStorage: TokenStorage,
    private val tokenValidator: TokenValidator,
    private val repository: AuthRepository
) : AuthManager {

    private val retrySignal = MutableStateFlow(0)

    override suspend fun retrySessionCheck() {
        retrySignal.value += 1
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override val authState: StateFlow<AuthState> = retrySignal
        .flatMapLatest { tokenStorage.tokens }
        .mapLatest { tokens ->
            when {
                tokens.refreshToken.isBlank() || tokens.accessToken.isBlank() -> {
                    Log.d("AuthManager", "No tokens found -> Unauthorized")
                    AuthState.Unauthorized
                }
                tokenValidator.isAccessTokenValid(tokens.accessToken) -> {
                    Log.d("AuthManager", "Access token valid -> Authorized")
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
                                when (val error = result.error) {
                                    is AppError.HttpError -> if (error.type == AppError.Http.UNAUTHORIZED) {
                                        tokenStorage.clearTokens()
                                        Log.d("AuthManager", "Token refreshing 401 -> Unauthorized")
                                        AuthState.Unauthorized
                                    } else {
                                        Log.d("AuthManager", "Token refreshing session failed -> SessionCheckFailed")
                                        AuthState.SessionCheckFailed
                                    }
                                    else ->  {
                                        Log.d("AuthManager", "Token refreshing session failed -> SessionCheckFailed")
                                        AuthState.SessionCheckFailed
                                    }
                                }
                            }
                        }
                    } catch (e: CancellationException) {
                        Log.e("AuthManager", "CancellationException", e)
                        throw e
                    } catch (e: Exception) {
                        Log.d("AuthManager", "Token refreshing session failed -> SessionCheckFailed", e)
                        AuthState.SessionCheckFailed
                    }
                }
            }
        }
        .stateIn(
            scope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
            started = SharingStarted.Eagerly,
            initialValue = AuthState.Loading
        )
}
