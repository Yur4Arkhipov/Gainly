package com.jacqulin.gainly.core.datastore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.FileStorage
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.tink.AeadSerializer
import com.google.crypto.tink.Aead
import com.jacqulin.gainly.core.datastore.AuthTokensSerializer
import com.jacqulin.gainly.core.datastore.model.AuthTokens
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

private const val AUTH_TOKENS_DATASTORE_FILE = "auth_tokens.json"

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Singleton
    @Provides
    fun provideAuthTokensDataStore(
        @ApplicationContext context: Context,
        aead: Aead,
    ): DataStore<AuthTokens> = DataStore.Builder(
        storage = FileStorage(
            serializer = AeadSerializer(
                aead = aead,
                wrappedSerializer = AuthTokensSerializer,
                associatedData = AUTH_TOKENS_DATASTORE_FILE.encodeToByteArray()
            ),
            produceFile = { context.dataStoreFile(AUTH_TOKENS_DATASTORE_FILE) }
        ),
        context = CoroutineScope(SupervisorJob() + Dispatchers.IO).coroutineContext
    )
        // Decryption failures surface as CorruptionException, so an unreadable session resets to logged out.
        .setCorruptionHandler(ReplaceFileCorruptionHandler { AuthTokens("", "") })
        .build()
}
