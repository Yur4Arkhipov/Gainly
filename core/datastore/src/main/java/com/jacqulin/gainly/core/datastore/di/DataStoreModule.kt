package com.jacqulin.gainly.core.datastore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private val Context.authTokensPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "auth_tokens_preferences"
)

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    internal fun providesAuthTokensDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> = context.authTokensPreferencesDataStore
}
