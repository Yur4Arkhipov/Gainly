package com.jacqulin.gainly.core.network.source.api

import android.app.Activity
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface AuthNetworkDataSource {

    suspend fun signIn(
        email: String,
        password: String
    ): Result<AuthData, AppError>

    suspend fun signUp(
        email: String,
        password: String
    ): Result<AuthData, AppError>

    suspend fun sendCodeToEmail(
        email: String
    ): Result<Unit, AppError>

    suspend fun verifyCode(
        email: String,
        code: Int
    ): Result<Unit, AppError>

    suspend fun signInGoogle(
        googleIdToken: String
    ): Result<AuthData, AppError>

    suspend fun getGoogleIdToken(
        activity: Activity
    ): Result<String, AppError>

    suspend fun logout(
        refreshToken: String
    ): Result<Unit, AppError>

    suspend fun signInTelegram(
        json: String
    ): Result<AuthData, AppError>

    suspend fun refreshToken(
        refreshToken: String
    ): Result<AuthData, AppError>
}
