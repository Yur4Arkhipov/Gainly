package com.jacqulin.gainly.core.network.source.api

import android.app.Activity
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AuthError

interface AuthNetworkDataSource {

    suspend fun signIn(
        email: String,
        password: String
    ): Result<AuthData, AuthError>

    suspend fun signUp(
        email: String,
        password: String
    ): Result<AuthData, AuthError>

    suspend fun sendCodeToEmail(
        email: String
    ): Result<Unit, AuthError>

    suspend fun verifyCode(
        email: String,
        code: Int
    ): Result<Unit, AuthError>

    suspend fun signInGoogle(
        googleIdToken: String
    ): Result<AuthData, AuthError>

    suspend fun getGoogleIdToken(
        activity: Activity
    ): Result<String, AuthError>

    suspend fun logout(
        refreshToken: String
    ): Result<Unit, AuthError>

    suspend fun signInTelegram(
        json: String
    ): Result<AuthData, AuthError>
}
