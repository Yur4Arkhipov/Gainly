# `:core:database`

- When changing workout tables, check `WorkoutEntity`, `ExerciseEntity`, and `SetEntity` against the queries in `WorkoutDao` and the entities registered in `GainlyDatabase`. Friend queries live in `FriendDao`.
- For schema changes, check the configuration in `DatabaseModule`. The current `fallbackToDestructiveMigration(true)` setting allows Room to recreate the database when no migration path exists.
