package com.jacqulin.gainly.core.network.service

import com.jacqulin.gainly.core.network.dto.avatar.AvatarResponseDto
import com.jacqulin.gainly.core.network.dto.avatar.AvatarsRequestDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

internal interface AvatarApiService {

    @GET("api/avatar")
    suspend fun getAvatar(
        @Header("Authorization") accessToken: String,
        @Query("username") username: String
    ): AvatarResponseDto

    @POST("api/avatars")
    suspend fun getAvatars(
        @Body request: AvatarsRequestDto
    ): Map<String, String>
}
