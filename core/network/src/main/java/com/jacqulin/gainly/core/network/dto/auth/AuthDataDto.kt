package com.jacqulin.gainly.core.network.dto.auth

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.AuthData
import kotlinx.serialization.Serializable

@Serializable
internal data class AuthDataDto(
    @SerializedName("accessToken")
    val accessToken: String,
    @SerializedName("refreshToken")
    val refreshToken: String,
)

internal fun AuthDataDto.toDomain() = AuthData(accessToken, refreshToken)
