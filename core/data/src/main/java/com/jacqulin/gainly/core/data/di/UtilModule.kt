package com.jacqulin.gainly.core.data.di

import com.jacqulin.gainly.core.data.util.TimeProvider
import com.jacqulin.gainly.core.data.util.TimeProviderImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UtilModule {

    @Provides
    @Singleton
    internal fun provideTimeProvider(): TimeProvider {
        return TimeProviderImpl()
    }
}
