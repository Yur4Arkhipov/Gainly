package com.jacqulin.gainly.core.network.dto.workout

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.WorkoutById
import kotlinx.serialization.Serializable

/**
 * DTO-модель для получения информации о тренировке по id тренировки.
 *
 * Вызывается из эндпоинтов:
 * - `workout/api/Workout/{workoutId}`
 *
 * Связанные модели: [WorkoutByIdDto] -> [ExerciseDto] -> [SetDto]
 *
 * @param date дата тренировки
 * @param workoutId id тренировки
 * @param exercises список упражнений
 */
@Serializable
internal data class WorkoutByIdDto(
    @SerializedName("date") val date: String,
    @SerializedName("id") val workoutId: String,
    @SerializedName("exercises") val exercises: List<ExerciseDto>
)

internal fun WorkoutByIdDto.toDomain(): WorkoutById = WorkoutById(
    workoutId = this.workoutId,
    date = this.date,
    exercises = this.exercises.map { it.toDomain() }
)
