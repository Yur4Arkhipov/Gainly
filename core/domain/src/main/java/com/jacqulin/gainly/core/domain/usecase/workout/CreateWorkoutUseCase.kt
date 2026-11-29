package com.jacqulin.gainly.core.domain.usecase.workout

import com.jacqulin.gainly.core.model.Workout
import com.jacqulin.gainly.core.model.WorkoutId
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface CreateWorkoutUseCase {
    suspend operator fun invoke(workout: Workout): Result<WorkoutId, AppError>
}
