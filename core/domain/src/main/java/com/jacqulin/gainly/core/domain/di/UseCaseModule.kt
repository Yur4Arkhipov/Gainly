package com.jacqulin.gainly.core.domain.di

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.data.usecase.auth.ClearTokensUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.GetGoogleIdTokenUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.GetRefreshTokenUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.LogoutUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SaveTokensUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SendCodeToEmailUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SignInGoogleUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SignInTelegramUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SignInUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.SignUpUseCaseImpl
import com.jacqulin.gainly.core.data.usecase.auth.VerifyCodeUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.workout.CreateWorkoutUseCase
import com.jacqulin.gainly.core.domain.usecase.workout.CreateWorkoutUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.workout.GetWorkoutByIdUseCase
import com.jacqulin.gainly.core.domain.usecase.workout.GetWorkoutByIdUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.time.Clock

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideClock(): Clock = Clock.System

    // Auth Use Cases
    @Provides
    fun provideSignInUseCase(repository: AuthRepository) : SignInUseCase {
        return SignInUseCaseImpl(repository)
    }

    @Provides
    fun provideSignUpUseCase(repository: AuthRepository) : SignUpUseCase {
        return SignUpUseCaseImpl(repository)
    }

    @Provides
    fun provideSaveTokensUseCase(tokenStorage: TokenStorage): SaveTokensUseCase {
        return SaveTokensUseCaseImpl(tokenStorage)
    }

    @Provides
    fun provideSendCodeToEmailUseCase(repository: AuthRepository) : SendCodeToEmailUseCase {
        return SendCodeToEmailUseCaseImpl(repository)
    }

    @Provides
    fun provideVerifyCodeUseCase(repository: AuthRepository) : VerifyCodeUseCase {
        return VerifyCodeUseCaseImpl(repository)
    }

    @Provides
    fun provideSignInGoogleUseCase(repository: AuthRepository) : SignInGoogleUseCase {
        return SignInGoogleUseCaseImpl(repository)
    }

    @Provides
    fun provideGetTokenUseCase(repository: AuthRepository) : GetGoogleIdTokenUseCase {
        return GetGoogleIdTokenUseCaseImpl(repository)
    }

    @Provides
    fun provideClearTokensUseCase(tokenStorage: TokenStorage) : ClearTokensUseCase {
        return ClearTokensUseCaseImpl(tokenStorage)
    }

    @Provides
    fun provideGetRefreshTokenUseCase(tokenStorage: TokenStorage) : GetRefreshTokenUseCase {
        return GetRefreshTokenUseCaseImpl(tokenStorage)
    }

    @Provides
    fun provideSignInTelegramUseCase(repository: AuthRepository) : SignInTelegramUseCase {
        return SignInTelegramUseCaseImpl(repository)
    }

    @Provides
    fun provideLogoutUseCase(
        repository: AuthRepository,
        getRefreshTokensUseCase: GetRefreshTokenUseCase
    ) : LogoutUseCase {
        return LogoutUseCaseImpl(repository, getRefreshTokensUseCase)
    }

    // Workout Use Cases
    @Provides
    fun provideCreateWorkoutUseCase(
        repository: WorkoutRepository,
        tokenStorage: TokenStorage,
    ): CreateWorkoutUseCase {
        return CreateWorkoutUseCaseImpl(
            workoutRepository = repository,
            tokenStorage = tokenStorage,
        )
    }

    @Provides
    fun provideGetWorkoutByIdUseCase(
        repository: WorkoutRepository,
        tokenStorage: TokenStorage
    ): GetWorkoutByIdUseCase {
        return GetWorkoutByIdUseCaseImpl(repository, tokenStorage)
    }
}
