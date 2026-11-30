package com.jacqulin.gainly.core.network.service

import com.jacqulin.gainly.core.network.dto.profile.ChangeUserNameRequestDto
import com.jacqulin.gainly.core.network.dto.profile.UserProfileDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Query

internal interface UserApiService {

     /**
     * Получение информации о пользователе
     */
    @GET("auth/api/user/me")
    suspend fun getAboutUserInfo(
        @Header("Authorization") accessToken: String,
    ): UserProfileDto

    @PATCH("auth/api/user/change-username")
    suspend fun changeUsername(
        @Header("Authorization") accessToken: String,
        @Body request: ChangeUserNameRequestDto
    )

    @DELETE("auth/api/user/DeleteUser")
    suspend fun deleteUser(
        @Header("Authorization") accessToken: String,
        @Query("email") email: String
    )
}
