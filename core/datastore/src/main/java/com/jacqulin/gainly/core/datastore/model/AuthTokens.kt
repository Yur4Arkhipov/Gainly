package com.jacqulin.gainly.core.datastore.model

import com.jacqulin.gainly.core.model.AuthData
import kotlinx.serialization.Serializable

@Serializable
data class AuthTokens(
    val accessToken: String,
    val refreshToken: String
)

internal fun AuthTokens.toAuthData() = AuthData(
    accessToken = accessToken,
    refreshToken = refreshToken
)
