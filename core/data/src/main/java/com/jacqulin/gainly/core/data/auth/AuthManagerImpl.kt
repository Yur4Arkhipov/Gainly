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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.time.Duration.Companion.milliseconds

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
        .combine(tokenStorage.tokens) { _, tokens -> tokens }
        .flatMapLatest { tokens -> flow {
            if (tokens.accessToken.isBlank() || tokens.refreshToken.isBlank()) {
                emit(AuthState.Unauthorized)
                return@flow
            }

            val expiresAt = tokenValidator.accessTokenExpiresAtMillis(tokens.accessToken)
            val waitMillis = expiresAt
                ?.minus(REFRESH_EARLY_MILLIS)
                ?.minus(System.currentTimeMillis()) ?: 0L

            if (waitMillis > 0) {
                emit(AuthState.Authorized)
                delay(waitMillis.milliseconds)
            }

            try {
                when (val result = repository.refreshToken(tokens.refreshToken)) {
                    is Result.Success -> {
                        tokenStorage.saveTokens(result.data)
                        emit(AuthState.Authorized)
                    }
                    is Result.Error -> {
                        val error = result.error
                        if (error is AppError.HttpError && error.type == AppError.Http.UNAUTHORIZED) {
                            tokenStorage.clearTokens()
                            emit(AuthState.Unauthorized)
                        } else {
                            emit(AuthState.SessionCheckFailed)
                        }
                    }
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                Log.w(TAG, "Session refresh failed", error)
                emit(AuthState.SessionCheckFailed)
            }
        } }
        .stateIn(
            scope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
            started = SharingStarted.Eagerly,
            initialValue = AuthState.Loading
        )

    private companion object {
        const val TAG = "AuthManager"
        val REFRESH_EARLY_MILLIS = TimeUnit.SECONDS.toMillis(60)
    }
}
