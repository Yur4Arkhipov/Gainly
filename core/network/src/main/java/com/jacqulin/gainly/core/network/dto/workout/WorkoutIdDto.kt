package com.jacqulin.gainly.core.network.dto.workout

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.WorkoutId
import kotlinx.serialization.Serializable

/**
 * DTO-модель для получения id тренировки
 *
 * Вызывается из эндпоинтов:
 * - `workout/api/Workout/create`
 *
 * @param workoutId id тренировки
 */
@Serializable
internal data class WorkoutIdDto(
    @SerializedName("workoutId") val workoutId: String
)

internal fun WorkoutIdDto.toDomain(): WorkoutId = WorkoutId(workoutId = workoutId)
