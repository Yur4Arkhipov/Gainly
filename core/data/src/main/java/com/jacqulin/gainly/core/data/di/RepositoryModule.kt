package com.jacqulin.gainly.core.data.di

import android.content.Context
import androidx.credentials.CredentialManager
import com.jacqulin.gainly.core.data.remote.service.AuthApiService
import com.jacqulin.gainly.core.data.remote.service.FriendsApiService
import com.jacqulin.gainly.core.data.local.dao.FriendDao
import com.jacqulin.gainly.core.data.local.dao.WorkoutDao
import com.jacqulin.gainly.core.data.remote.service.AvatarApiService
import com.jacqulin.gainly.core.data.remote.service.WorkoutApiService
import com.jacqulin.gainly.core.data.repository.AuthRepositoryImpl
import com.jacqulin.gainly.core.data.repository.AvatarRepositoryImpl
import com.jacqulin.gainly.core.data.repository.FriendsRepositoryImpl
import com.jacqulin.gainly.core.data.repository.TimeProviderImpl
import com.jacqulin.gainly.core.data.repository.UserProfileRepositoryImpl
import com.jacqulin.gainly.core.data.repository.WorkoutRepositoryImpl
import com.jacqulin.gainly.core.data.repository.api.UserProfileRepository
import com.jacqulin.gainly.core.data.repository.impl.UserProfileRepositoryImpl
import com.jacqulin.gainly.core.domain.repository.AuthRepository
import com.jacqulin.gainly.core.domain.repository.AvatarRepository
import com.jacqulin.gainly.core.domain.repository.FriendsRepository
import com.jacqulin.gainly.core.domain.repository.TimeProvider
import com.jacqulin.gainly.core.domain.repository.UserProfileRepository
import com.jacqulin.gainly.core.domain.repository.WorkoutRepository
import com.jacqulin.gainly.core.network.ProfileNetworkDataSource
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
        api: FriendsApiService,
        friendDao: FriendDao,
    ): FriendsRepository {
        return FriendsRepositoryImpl(api, friendDao)
    }

    @Provides
    @Singleton
    fun provideWorkoutRepository(
        api: WorkoutApiService,
        workoutDao: WorkoutDao,
    ): WorkoutRepository {
        return WorkoutRepositoryImpl(api, workoutDao)
    }

    @Provides
    @Singleton
    fun provideAvatarRepository(
        api: AvatarApiService
    ): AvatarRepository {
        return AvatarRepositoryImpl(api)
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
