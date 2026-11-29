package com.jacqulin.gainly.core.model

/**
 * Domain-модель упражнения
 *
 * Связанные модели: [com.jacqulin.gainly.core.domain.model.workout.WorkoutById] -> [Exercise] -> [com.jacqulin.gainly.core.domain.model.workout.Set]
 *
 * @param title название упражнения
 * @param sets список повторений
 */
data class Exercise(
    val title: String,
    val sets: List<Set>
)
