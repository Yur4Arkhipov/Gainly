# `:feature:onboarding`

- When changing onboarding pages, check `OnboardingModel`, `OnboardingItem`, and `OnboardingPager`. The start screen lives separately from the swipeable pages in `OnboardingStartScreen.kt`.
- Report onboarding completion through the callback in `OnboardingNavigation.kt`. The `RootViewModel` in `:app` records that onboarding has been shown and selects the next graph.
