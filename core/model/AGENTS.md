# `:core:model`

- Choose the model that matches the operation. Workouts have distinct representations in `Workout`, `WorkoutListItem`, `WorkoutById`, and `WorkoutId`. Before changing fields, check the DTO mappings and callers that use the affected model.
- Keep wire-format field names in the DTOs in `:core:network` and Room table definitions in `:core:database`. Use this module for the data exchanged between application layers.
