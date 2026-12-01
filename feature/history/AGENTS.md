# `:feature:history`

- When changing date selection, trace it from the calendar components through `HistoryEvent` and `HistoryViewModel` to `HistoryViewState`. The implementation in `Reducer.kt` is commented out.
- Display workouts using the local models `WorkoutCardUi`, `ExerciseInfoUi`, and `SetInfoUi` and the states in `WorkoutsUiState`. When changing workout deletion, verify that the list updates for the selected date.
