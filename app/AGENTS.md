# `:app`

- When changing the startup flow, trace it from `RootViewModel` through `RootScreen` to the authentication, onboarding, and main navigation graphs. `markOnboardingComplete()` records that onboarding has been shown through `OnboardingDataStore`.
- Connect feature routes in `MainNavGraph.kt`. For tab changes, also check `TopLevelDestination.kt` and `AppState.kt`, which connect tab selection to navigation.
