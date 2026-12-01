# `:core:network`

- When changing an endpoint, trace it from the Retrofit service and DTOs to the corresponding `NetworkDataSource` interface and implementation. For workouts, check `WorkoutApiService`, `WorkoutNetworkDataSource`, and `WorkoutNetworkDataSourceImpl`.
- Look in `NetworkModule` for client and service creation and in `NetworkDataSourceModule` for data source bindings. Check the contract used by the repository in `:core:data`.
