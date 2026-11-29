package com.jacqulin.gainly.core.domain.di

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.AuthRepository
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.domain.usecase.auth.api.ClearTokensUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.GetGoogleIdTokenUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.GetRefreshTokenUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.LogoutUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SaveTokensUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SendCodeToEmailUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInGoogleUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInTelegramUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignInUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.SignUpUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.api.VerifyCodeUseCase
import com.jacqulin.gainly.core.domain.usecase.auth.impl.ClearTokensUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.GetGoogleIdTokenUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.GetRefreshTokenUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.LogoutUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SaveTokensUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SendCodeToEmailUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SignInGoogleUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SignInTelegramUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SignInUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.SignUpUseCaseImpl
import com.jacqulin.gainly.core.domain.usecase.auth.impl.VerifyCodeUseCaseImpl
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
    internal fun provideSignInUseCase(repository: AuthRepository) : SignInUseCase {
        return SignInUseCaseImpl(repository)
    }

    @Provides
    internal fun provideSignUpUseCase(repository: AuthRepository) : SignUpUseCase {
        return SignUpUseCaseImpl(repository)
    }

    @Provides
    internal fun provideSaveTokensUseCase(tokenStorage: TokenStorage): SaveTokensUseCase {
        return SaveTokensUseCaseImpl(tokenStorage)
    }

    @Provides
    internal fun provideSendCodeToEmailUseCase(repository: AuthRepository) : SendCodeToEmailUseCase {
        return SendCodeToEmailUseCaseImpl(repository)
    }

    @Provides
    internal fun provideVerifyCodeUseCase(repository: AuthRepository) : VerifyCodeUseCase {
        return VerifyCodeUseCaseImpl(repository)
    }

    @Provides
    internal fun provideSignInGoogleUseCase(repository: AuthRepository) : SignInGoogleUseCase {
        return SignInGoogleUseCaseImpl(repository)
    }

    @Provides
    internal fun provideGetTokenUseCase(repository: AuthRepository) : GetGoogleIdTokenUseCase {
        return GetGoogleIdTokenUseCaseImpl(repository)
    }

    @Provides
    internal fun provideClearTokensUseCase(tokenStorage: TokenStorage) : ClearTokensUseCase {
        return ClearTokensUseCaseImpl(tokenStorage)
    }

    @Provides
    internal fun provideGetRefreshTokenUseCase(tokenStorage: TokenStorage) : GetRefreshTokenUseCase {
        return GetRefreshTokenUseCaseImpl(tokenStorage)
    }

    @Provides
    internal fun provideSignInTelegramUseCase(repository: AuthRepository) : SignInTelegramUseCase {
        return SignInTelegramUseCaseImpl(repository)
    }

    @Provides
    internal fun provideLogoutUseCase(
        repository: AuthRepository,
        getRefreshTokensUseCase: GetRefreshTokenUseCase
    ) : LogoutUseCase {
        return LogoutUseCaseImpl(repository, getRefreshTokensUseCase)
    }

    // Workout Use Cases
    @Provides
    internal fun provideCreateWorkoutUseCase(
        repository: WorkoutRepository,
        tokenStorage: TokenStorage,
    ): CreateWorkoutUseCase {
        return CreateWorkoutUseCaseImpl(
            workoutRepository = repository,
            tokenStorage = tokenStorage,
        )
    }

    @Provides
    internal fun provideGetWorkoutByIdUseCase(
        repository: WorkoutRepository,
        tokenStorage: TokenStorage
    ): GetWorkoutByIdUseCase {
        return GetWorkoutByIdUseCaseImpl(repository, tokenStorage)
    }
}
