# `:feature:profile`

- For the user card and profile actions, work with `ProfileViewModel`, `ProfileEvent`, and `ProfileUiState`. Account settings have their own `AccountSettingsViewModel`, events, and effects.
- When changing username updates or account deletion, check the corresponding use case in `:core:domain`. Check navigation between the profile and settings screens against `ProfileNavigation.kt`.
