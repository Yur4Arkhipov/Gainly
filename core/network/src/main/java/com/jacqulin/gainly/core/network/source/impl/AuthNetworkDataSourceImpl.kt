package com.jacqulin.gainly.core.network.source.impl

import android.app.Activity
import android.util.Log
import com.jacqulin.gainly.core.model.AuthData
import com.jacqulin.gainly.core.network.dto.auth.AuthRequestDto
import com.jacqulin.gainly.core.network.dto.auth.GoogleSignInRequestDto
import com.jacqulin.gainly.core.network.dto.auth.LogoutRequestDto
import com.jacqulin.gainly.core.network.dto.auth.OtpRequestDto
import com.jacqulin.gainly.core.network.dto.auth.TelegramAuthRequestDto
import com.jacqulin.gainly.core.network.service.AuthApiService
import com.jacqulin.gainly.core.network.source.api.AuthNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AuthError
import com.jacqulin.gainly.core.util.errors.ErrorHandler
import kotlinx.serialization.json.Json
import javax.inject.Inject

internal class AuthNetworkDataSourceImpl @Inject constructor(
    private val api: AuthApiService
): AuthNetworkDataSource {

    override suspend fun signIn(
        email: String,
        password: String
    ): Result<AuthData, AuthError> {
        return try {
            val request = AuthRequestDto(email, password)
            val response = api.login(request = request)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): Result<AuthData, AuthError> {
        return try {
            val request = AuthRequestDto(email, password)
            val response = api.register(request = request)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun sendCodeToEmail(
        email: String
    ): Result<Unit, AuthError> {
        return try {
            val response = api.sendCodeToEmail(email = email)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun verifyCode(
        email: String,
        code: Int
    ): Result<Unit, AuthError> {
        return try {
            val request = OtpRequestDto(email, code)
            val response = api.verifyCode(request = request)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun signInGoogle(
        googleIdToken: String
    ): Result<AuthData, AuthError> {
        return try {
            val request = GoogleSignInRequestDto(googleIdToken)
            val response = api.loginGoogle(request = request)
            Result.Success(response)
        }  catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun getGoogleIdToken(activity: Activity): Result<String, AuthError> {
        TODO("Not yet implemented")
    }

    override suspend fun logout(refreshToken: String): Result<Unit, AuthError> {
        return try {
            val request = LogoutRequestDto(refreshToken)
            val response = api.logout(request = request)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }

    override suspend fun signInTelegram(json: String): Result<AuthData, AuthError> {
        return try {
            Log.d("signInWithTelegram", "json: $json")
            val dto = Json.decodeFromString<TelegramAuthRequestDto>(json)
            Log.d("signInWithTelegram", "dto: $dto")
            val request = TelegramAuthRequestDto(
                id = dto.id,
                firstName = dto.firstName,
                lastName = dto.lastName,
                username = dto.username,
                photoUrl = dto.photoUrl,
                authDate = dto.authDate,
                hash = dto.hash
            )
            val response = api.loginTelegram(request = request)
            Result.Success(response)
        } catch (e: Throwable) {
            Result.Error(ErrorHandler.mapAuthError(e))
        }
    }
}
