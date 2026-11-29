package com.jacqulin.gainly.core.data.repository.impl

import android.app.Activity
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.network.source.api.AuthNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.ErrorHandler
import jakarta.inject.Inject

internal class AuthRepositoryImpl @Inject constructor(
    private val network: AuthNetworkDataSource,
    private val credentialManager: CredentialManager,
): AuthRepository {

    override suspend fun signIn(
        email: String,
        password: String
    ): Result<AuthData, AppError> {
        return network.signIn(email, password)
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): Result<AuthData, AppError> {
        return network.signUp(email, password)
    }

    override suspend fun sendCodeToEmail(email: String): Result<Unit, AppError> {
        return network.sendCodeToEmail(email)
    }

    override suspend fun verifyCode(
        email: String,
        code: Int
    ): Result<Unit, AppError> {
        return network.verifyCode(email, code)
    }

    override suspend fun signInGoogle(googleIdToken: String): Result<AuthData, AppError> {
        return network.signInGoogle(googleIdToken)
    }

    override suspend fun getGoogleIdToken(activity: Activity): Result<String, AppError> {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId("633406420004-df1mg5vj1nt590r3mf2ha13go3u1937b.apps.googleusercontent.com")
            .setFilterByAuthorizedAccounts(false)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        return try {
            val result = credentialManager.getCredential(activity, request)
            val credential = result.credential
            Log.d("GOOGLE_CRED", "credential type: ${credential.type}")
            val googleIdToken = if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                GoogleIdTokenCredential.createFrom(credential.data).idToken
            } else null
            googleIdToken?.let { Result.Success(it) }
                ?: Result.Error(AppError.GoogleError(AppError.Google.NO_TOKEN))
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun logout(refreshToken: String): Result<Unit, AppError> {
        return network.logout(refreshToken)
    }

    override suspend fun signInTelegram(json: String): Result<AuthData, AppError> {
        return network.signInTelegram(json)
    }

    override suspend fun refreshToken(refreshToken: String): Result<AuthData, AppError> {
        return network.refreshToken(refreshToken)
    }
}
