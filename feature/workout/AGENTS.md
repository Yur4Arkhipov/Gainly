# `:feature:workout`

- Keep form changes consistent with `CreateWorkoutEvent`, `CreateWorkoutUiState`, and `CreateWorkoutViewModel`. Both form pages, `WorkoutInfoPage` and `WorkoutExercisesPage`, edit the same workout.
- When changing exercises or sets, check how the form edits `WorkoutExerciseUi` and `WorkoutSetUi` and how it converts them when saving through `CreateWorkoutUseCase`.
