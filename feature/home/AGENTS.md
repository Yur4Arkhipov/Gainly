# `:feature:home`

- Keep the home screen's navigation entry points in `HomeNavigation.kt`. The app graph uses `homeSection`, and callers navigate to the tab through `navigateToHome`.
- Edit workout cards in `TrainingCard.kt` and `BalancedTrainingCards.kt`. When changing the data source, check `HomeViewModel`. The Gradle build file marks the direct dependency on `:core:data` as temporary.
