package com.jacqulin.gainly.core.domain.usecase.workout

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.model.Workout
import com.jacqulin.gainly.core.model.WorkoutId
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.WorkoutError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

internal class CreateWorkoutUseCaseImpl @Inject constructor(
    private val workoutRepository: WorkoutRepository,
    private val tokenStorage: TokenStorage,
) : CreateWorkoutUseCase {
    override suspend operator fun invoke(workout: Workout): Result<WorkoutId, AppError> {
        val accessToken = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return workoutRepository.createWorkout(accessToken, workout)
    }
}
