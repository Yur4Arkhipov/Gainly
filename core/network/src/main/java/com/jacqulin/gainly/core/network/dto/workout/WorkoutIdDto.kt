package com.jacqulin.gainly.core.network.dto.workout

import com.google.gson.annotations.SerializedName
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
