package com.jacqulin.gainly.core.data.di

import com.jacqulin.gainly.core.data.auth.AuthManager
import com.jacqulin.gainly.core.data.auth.AuthManagerImpl
import com.jacqulin.gainly.core.data.auth.JwtTokenValidator
import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.auth.TokenStorageImpl
import com.jacqulin.gainly.core.data.auth.TokenValidator
import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.datastore.AuthTokensDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthModule {

    @Provides
    fun provideTokenStorage(tokenDataStore: AuthTokensDataStore) : TokenStorage {
        return TokenStorageImpl(tokenDataStore)
    }

    @Provides
    fun provideTokenValidator(): TokenValidator = JwtTokenValidator()

    @Provides
    @Singleton
    fun provideAuthManager(
        tokenStorage: TokenStorage,
        tokenValidator: TokenValidator,
        repository: AuthRepository,
    ): AuthManager {
        return AuthManagerImpl(tokenStorage, tokenValidator, repository)
    }
}
