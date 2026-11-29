package com.jacqulin.gainly.core.network.di

import com.jacqulin.gainly.core.network.source.api.AuthNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.AvatarNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.FriendsNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.ProfileNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.WorkoutNetworkDataSource
import com.jacqulin.gainly.core.network.source.impl.AuthNetworkDataSourceImpl
import com.jacqulin.gainly.core.network.source.impl.AvatarNetworkDataSourceImpl
import com.jacqulin.gainly.core.network.source.impl.FriendsNetworkDataSourceImpl
import com.jacqulin.gainly.core.network.source.impl.ProfileNetworkDataSourceImpl
import com.jacqulin.gainly.core.network.source.impl.WorkoutNetworkDataSourceImpl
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

    @Binds
    @Singleton
    internal abstract fun bindsWorkoutNetworkDataSource(
        impl: WorkoutNetworkDataSourceImpl
    ): WorkoutNetworkDataSource

    @Binds
    @Singleton
    internal abstract fun bindsFriendsNetworkDataSource(
        impl: FriendsNetworkDataSourceImpl
    ): FriendsNetworkDataSource

    @Binds
    @Singleton
    internal abstract fun bindsAuthNetworkDataSource(
        impl: AuthNetworkDataSourceImpl
    ): AuthNetworkDataSource
}
