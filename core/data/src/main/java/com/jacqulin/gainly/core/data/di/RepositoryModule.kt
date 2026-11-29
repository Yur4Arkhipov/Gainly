package com.jacqulin.gainly.core.data.di

import android.content.Context
import androidx.credentials.CredentialManager
import com.jacqulin.gainly.core.data.local.dao.FriendDao
import com.jacqulin.gainly.core.data.local.dao.WorkoutDao
import com.jacqulin.gainly.core.data.remote.service.AuthApiService
import com.jacqulin.gainly.core.data.repository.AuthRepositoryImpl
import com.jacqulin.gainly.core.data.repository.TimeProviderImpl
import com.jacqulin.gainly.core.data.repository.api.AvatarRepository
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.data.repository.api.UserProfileRepository
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.data.repository.impl.AvatarRepositoryImpl
import com.jacqulin.gainly.core.data.repository.impl.FriendsRepositoryImpl
import com.jacqulin.gainly.core.data.repository.impl.UserProfileRepositoryImpl
import com.jacqulin.gainly.core.data.repository.impl.WorkoutRepositoryImpl
import com.jacqulin.gainly.core.domain.repository.AuthRepository
import com.jacqulin.gainly.core.domain.repository.TimeProvider
import com.jacqulin.gainly.core.network.source.api.AvatarNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.FriendsNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.ProfileNetworkDataSource
import com.jacqulin.gainly.core.network.source.api.WorkoutNetworkDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCredentialManager(@ApplicationContext context: Context): CredentialManager {
        return CredentialManager.create(context)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: AuthApiService,
        credentialManager: CredentialManager,
    ): AuthRepository {
        return AuthRepositoryImpl(api, credentialManager)
    }

    @Provides
    @Singleton
    fun provideFriendsRepository(
        networkDataSource: FriendsNetworkDataSource,
        friendDao: FriendDao,
    ): FriendsRepository {
        return FriendsRepositoryImpl(networkDataSource, friendDao)
    }

    @Provides
    @Singleton
    fun provideWorkoutRepository(
        networkDataSource: WorkoutNetworkDataSource,
        workoutDao: WorkoutDao,
    ): WorkoutRepository {
        return WorkoutRepositoryImpl(networkDataSource, workoutDao)
    }

    @Provides
    @Singleton
    fun provideAvatarRepository(
        networkDataSource: AvatarNetworkDataSource
    ): AvatarRepository {
        return AvatarRepositoryImpl(networkDataSource)
    }

    @Provides
    @Singleton
    fun provideTimeProvider(): TimeProvider {
        return TimeProviderImpl()
    }

    @Provides
    @Singleton
    fun provideUserProfileRepository(
        networkDataSource: ProfileNetworkDataSource
    ): UserProfileRepository {
        return UserProfileRepositoryImpl(networkDataSource)
    }
}
