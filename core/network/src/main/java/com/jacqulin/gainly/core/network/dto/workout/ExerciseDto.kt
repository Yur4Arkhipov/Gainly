package com.jacqulin.gainly.core.network.dto.workout

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.Exercise
import kotlinx.serialization.Serializable

/**
 * DTO-модель для получения информации об упражнениях по id тренировки.
 *
 * Связанные модели: [WorkoutByIdDto] -> [ExerciseDto] -> [SetDto]
 *
 * @param title Название упражнения.
 * @param sets Список подходов.
 */
@Serializable
internal data class ExerciseDto(
    @SerializedName("name") val title: String,
    @SerializedName("sets") val sets: List<SetDto>
)

internal fun Exercise.toDto(): ExerciseDto = ExerciseDto(
    title = this.title,
    sets = this.sets.map { it.toDto() }
)

internal fun ExerciseDto.toDomain(): Exercise = Exercise(
    title = this.title,
    sets = this.sets.map { it.toDomain() }
)
