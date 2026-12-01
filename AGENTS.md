# Repository Guidelines

Gainly is an Android app for tracking workouts and viewing friends' results. Read the local AGENTS.md before changing a module. See `settings.gradle.kts` for the list of included modules.

## Module responsibilities

- Connect user flows in `:app`. Each screen and its navigation functions belong to the corresponding `:feature:*` module. The navigation graphs in `:app` connect those features. When changing a route argument, check both the caller and the destination.
- For data changes, trace the call from the ViewModel through the use case in `:core:domain` to the repository interface in `:core:data`. Network DTOs, Room entities, and screen models represent the data differently. Make the change in the layer that owns the affected contract.
- Look for shared models in `:core:model`, network services in `:core:network`, tables and DAOs in `:core:database`, and preferences and persisted session data in `:core:datastore`. When replacing an implementation, check its Hilt binding.
- Build screens with Jetpack Compose. Before creating a shared component, check the theme and icons in `:core:designsystem` and the input fields and loading indicators in `:core:util`.
- Keep library versions and Gradle plugins consistent with `gradle/libs.versions.toml`. Declare inter-module dependencies in the consuming module's build file.

## Verifying changes

Run the Gradle Wrapper from the project root. CI uses JDK 17 to build the debug variant. Use the following PowerShell commands.

- `.\gradlew.bat :app:assembleDebug` builds the app with all included features.
- `.\gradlew.bat :feature:history:testDebugUnitTest` runs the history module's local tests. To run a single class, append `--tests "com.jacqulin.gainly.feature.history.ExampleUnitTest"`.
- `.\gradlew.bat :feature:history:connectedDebugAndroidTest` runs the module's instrumented tests on a connected device or emulator.
