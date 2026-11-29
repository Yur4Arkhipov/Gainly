package com.jacqulin.gainly.core.network.di

import com.jacqulin.gainly.core.network.source.api.AvatarNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.ProfileNetworkDataSource
import com.jacqulin.gainly.core.network.source.impl.AvatarNetworkDataSourceImpl
import com.jacqulin.gainly.core.network.source.impl.ProfileNetworkDataSourceImpl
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
    internal abstract fun bindsProfileNetworkDataSource(
        impl: ProfileNetworkDataSourceImpl,
    ): ProfileNetworkDataSource

    @Binds
    @Singleton
    internal abstract fun bindsAvatarNetworkDataSource(
        impl: AvatarNetworkDataSourceImpl
    ): AvatarNetworkDataSource
}
