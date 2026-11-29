package com.jacqulin.gainly.core.network.service

import com.jacqulin.gainly.core.network.dto.auth.AuthDataDto
import com.jacqulin.gainly.core.network.dto.auth.AuthRequestDto
import com.jacqulin.gainly.core.network.dto.auth.GoogleSignInRequestDto
import com.jacqulin.gainly.core.network.dto.auth.LogoutRequestDto
import com.jacqulin.gainly.core.network.dto.auth.OtpRequestDto
import com.jacqulin.gainly.core.network.dto.auth.RefreshTokenDto
import com.jacqulin.gainly.core.network.dto.auth.TelegramAuthRequestDto
import retrofit2.http.Body
import retrofit2.http.HTTP
import retrofit2.http.POST
import retrofit2.http.Path

internal interface AuthApiService {

    @POST("auth/api/auth/login")
    suspend fun login(
        @Body request: AuthRequestDto
    ): AuthDataDto

    @POST("auth/api/auth/register")
    suspend fun register(
        @Body request: AuthRequestDto
    ): AuthDataDto

    @POST("auth/api/auth/refresh")
    suspend fun refresh(
        @Body request: RefreshTokenDto
    ): AuthDataDto

    @POST("auth/api/auth/email_code/{email}")
    suspend fun sendCodeToEmail(
        @Path("email") email: String
    )

    @POST("auth/api/auth/email_code/verify")
    suspend fun verifyCode(
        @Body request: OtpRequestDto
    )

    @POST("auth/api/auth/google")
    suspend fun loginGoogle(
        @Body request: GoogleSignInRequestDto
    ): AuthDataDto

    @HTTP(method = "DELETE", path = "auth/api/auth/logout", hasBody = true)
    suspend fun logout(
        @Body request: LogoutRequestDto
    )

    @POST("auth/api/auth/tgloginByWidget")
    suspend fun loginTelegram(
        @Body request: TelegramAuthRequestDto
    ): AuthDataDto
}
