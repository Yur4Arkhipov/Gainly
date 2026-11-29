package com.jacqulin.gainly.core.model

/**
 * Domain-модель тренировке по id тренировки.
 *
 * Связанные модели: [WorkoutById] -> [Exercise] -> [kotlin.collections.Set]
 *
 * @param workoutId id тренировки
 * @param date дата тренировки
 * @param exercises список упражнений
 */
data class WorkoutById(
    val workoutId: String,
    val date: String,
    val exercises: List<Exercise>
)
