# `:core:data`

- Define repository contracts alongside `WorkoutRepository` and `FriendsRepository`. Bind each implementation to its interface in `RepositoryModule`. The `:core:domain` module imports these interfaces.
- When changing session handling, review `AuthManagerImpl`, `TokenStorageImpl`, and `JwtTokenValidator` together. Token persistence relies on `:core:datastore`.
- For workout history, trace the active methods in `WorkoutRepositoryImpl`. The Room synchronization code in this class is commented out.
