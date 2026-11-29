package com.jacqulin.gainly.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey
    val id: String,
    val date: String
)

//data class WorkoutWithExercises(
//    @Embedded
//    val workout: WorkoutEntity,
//    @Relation(
//        parentColumn = "id",
//        entityColumn = "workoutId"
//    )
//    val exercises: List<ExerciseWithSets>
//)
//
//data class ExerciseWithSets(
//    @Embedded
//    val exercise: ExerciseEntity,
//    @Relation(
//        parentColumn = "id",
//        entityColumn = "exerciseId"
//    )
//    val sets: List<WorkoutSetEntity>
//)