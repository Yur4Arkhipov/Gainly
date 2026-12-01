# `:core:util`

- For shared operation results and loading states, check `Result.kt` and `UiState.kt`. When adding an error, trace its handling through `ErrorHandler` and its UI representation through `ErrorUiMapper`.
- When changing authentication fields, check the shared `CustomTextField`, `EmailTextField`, and `PasswordTextField` components. They live here alongside the loading indicators and use `:core:designsystem`.
