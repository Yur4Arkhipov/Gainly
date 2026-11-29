package com.jacqulin.gainly.core.data.auth

/**
 * Interface for validate jwt access token
 */
interface TokenValidator {
    suspend fun isAccessTokenValid(accessToken: String): Boolean
    fun accessTokenExpiresAtMillis(accessToken: String): Long?
}

