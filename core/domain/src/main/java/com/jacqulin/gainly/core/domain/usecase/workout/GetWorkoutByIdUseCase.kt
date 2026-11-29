package com.jacqulin.gainly.core.domain.usecase.workout

import com.jacqulin.gainly.core.model.WorkoutById
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError

interface GetWorkoutByIdUseCase {
    suspend operator fun invoke(workoutId: String): Result<WorkoutById, AppError>
}
