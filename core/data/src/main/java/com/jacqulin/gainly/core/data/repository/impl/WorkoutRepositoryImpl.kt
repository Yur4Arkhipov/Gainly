package com.jacqulin.gainly.core.data.repository.impl

import com.jacqulin.gainly.core.data.local.dao.WorkoutDao
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.model.Workout
import com.jacqulin.gainly.core.model.WorkoutById
import com.jacqulin.gainly.core.model.WorkoutId
import com.jacqulin.gainly.core.network.source.api.WorkoutNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.WorkoutError
import javax.inject.Inject

class WorkoutRepositoryImpl @Inject constructor(
    private val network: WorkoutNetworkDataSource,
    private val workoutDao: WorkoutDao
) : WorkoutRepository {

    override suspend fun createWorkout(
        accessToken: String,
        workout: Workout
    ): Result<WorkoutId, WorkoutError> {
        return network.createWorkout(accessToken, workout)
    }

    override suspend fun getWorkoutHistory(
        accessToken: String,
        from: String,
        to: String,
        last: Int
    ): Result<List<Workout>, WorkoutError> {
        return network.getWorkoutHistory(accessToken, from, to, last)
    }

    override suspend fun getFriendWorkoutHistory(
        accessToken: String,
        username: String,
        from: String,
        to: String,
        last: Int
    ): Result<List<Workout>, AppError> {
        return network.getFriendWorkoutHistory(accessToken, username, from, to, last)
    }

    override suspend fun getWorkoutById(
        accessToken: String,
        workoutId: String
    ): Result<WorkoutById, WorkoutError> {
        return network.getWorkoutById(accessToken, workoutId)
    }

    override suspend fun deleteWorkout(
        accessToken: String,
        workoutId: String
    ): Result<Unit, AppError> {
        return network.deleteWorkout(accessToken, workoutId)
    }

    //
//    private suspend fun syncWorkoutsToDatabase(workouts: List<com.jacqulin.gainly.core.data.remote.dto.workout.WorkoutItemDto>) {
//        workouts.forEach { dto ->
//            val workoutEntity = com.jacqulin.gainly.core.data.local.entity.WorkoutEntity(
//                id = dto.id,
//                date = dto.date
//            )
//            workoutDao.insertWorkout(workoutEntity)
//
//            // Сохраняем упражнения если они есть
//            dto.exercises?.let { exercises ->
//                val exerciseDtos = exercises.filterIsInstance<ExerciseDto>()
//                val exerciseEntities = exerciseDtos.mapIndexed { index, exercise ->
//                    exercise.toEntity(dto.id, index)
//                }
//                workoutDao.insertExercises(exerciseEntities)
//
//                // Сохраняем подходы
//                exerciseEntities.forEachIndexed { index, exerciseEntity ->
//                    val setEntities = exerciseDtos.getOrNull(index)?.sets?.map {
//                        it.toEntity(exerciseEntity.id)
//                    } ?: emptyList()
//                    workoutDao.insertSets(setEntities)
//                }
//            }
//        }
//    }

//    private suspend fun syncSingleWorkoutToDatabase(response: com.jacqulin.gainly.core.data.remote.dto.workout.WorkoutResponseDto) {
//        val workoutEntity = response.toEntity()
//        workoutDao.insertWorkout(workoutEntity)
//
//        val exerciseEntities = response.exercises.mapIndexed { index, exercise ->
//            exercise.toEntity(response.id, index)
//        }
//        workoutDao.insertExercises(exerciseEntities)
//
//        exerciseEntities.forEachIndexed { index, exerciseEntity ->
//            val setEntities = response.exercises.getOrNull(index)?.sets?.map {
//                it.toEntity(exerciseEntity.id)
//            } ?: emptyList()
//            workoutDao.insertSets(setEntities)
//        }
//    }
}
