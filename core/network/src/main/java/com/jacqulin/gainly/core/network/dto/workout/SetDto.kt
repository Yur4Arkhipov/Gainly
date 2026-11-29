package com.jacqulin.gainly.core.network.dto.workout

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.Set
import kotlinx.serialization.Serializable

/**
 * DTO-модель для получения информации о подходах по id тренировки.
 *
 * Связанные модели: [WorkoutByIdDto] -> [ExerciseDto] -> [SetDto]
 *
 * @param reps количество повторов
 * @param weight вес
 * @param isOwnWeight флаг использования собственного веса
 */
@Serializable
internal data class SetDto(
    @SerializedName("reps") val reps: Int,
    @SerializedName("weight") val weight: Int,
    @SerializedName("isOwnWeight") val isOwnWeight: Boolean
)

internal fun Set.toDto(): SetDto = SetDto(
    reps = this.reps,
    weight = this.weight,
    isOwnWeight = this.isOwnWeight
)

internal fun SetDto.toDomain(): Set = Set(
    reps = this.reps,
    weight = this.weight,
    isOwnWeight = this.isOwnWeight
)
