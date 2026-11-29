package com.jacqulin.gainly.core.datastore

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.jacqulin.gainly.core.datastore.model.AuthTokens
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

/**
 * Plain JSON serializer for [com.jacqulin.gainly.core.datastore.model.AuthTokens].
 *
 * Encryption is handled externally by [AeadSerializer] (from datastore-tink),
 * which wraps this serializer in [DataStoreModule].
 */
object AuthTokensSerializer : Serializer<AuthTokens> {

    override val defaultValue: AuthTokens = AuthTokens(
        accessToken = "",
        refreshToken = ""
    )

    override suspend fun readFrom(input: InputStream): AuthTokens {
        return try {
            Json.decodeFromString(
                deserializer = AuthTokens.serializer(),
                string = input.readBytes().decodeToString()
            )
        } catch (e: SerializationException) {
            throw CorruptionException("Unable to deserialize SessionData", e)
        }
    }

    override suspend fun writeTo(t: AuthTokens, output: OutputStream) {
        withContext(Dispatchers.IO) {
            output.write(Json.encodeToString(AuthTokens.serializer(), t).encodeToByteArray())
        }
    }
}
