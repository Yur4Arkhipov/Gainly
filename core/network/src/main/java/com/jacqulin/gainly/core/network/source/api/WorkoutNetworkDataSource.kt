package com.jacqulin.gainly.core.network.source.api

import com.jacqulin.gainly.core.model.Workout
import com.jacqulin.gainly.core.model.WorkoutById
import com.jacqulin.gainly.core.model.WorkoutId
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.WorkoutError

interface WorkoutNetworkDataSource {

    suspend fun createWorkout(
        accessToken: String,
        workout: Workout
    ): Result<WorkoutId, WorkoutError>

    suspend fun getWorkoutHistory(
        accessToken: String,
        from: String,
        to: String,
        last: Int
    ): Result<List<Workout>, WorkoutError>

    suspend fun getFriendWorkoutHistory(
        accessToken: String,
        username: String,
        from: String,
        to: String,
        last: Int
    ): Result<List<Workout>, AppError>

    suspend fun getWorkoutById(
        accessToken: String,
        workoutId: String
    ): Result<WorkoutById, WorkoutError>

    suspend fun deleteWorkout(
        accessToken: String,
        workoutId: String
    ): Result<Unit, AppError>
}
