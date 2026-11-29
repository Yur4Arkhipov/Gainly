package com.jacqulin.gainly.core.network.di

import com.jacqulin.gainly.core.network.ProfileNetworkDataSource
import com.jacqulin.gainly.core.network.ProfileNetworkDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkDataSourceModule {

    @Binds
    @Singleton
    internal abstract fun bindsNetworkDataSource(
        impl: ProfileNetworkDataSourceImpl,
    ): ProfileNetworkDataSource
}
