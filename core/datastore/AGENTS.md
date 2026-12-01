# `:core:datastore`

- Keep token serialization and encryption separate. `AuthTokensSerializer` reads and writes JSON for `AuthTokens`, and `DataStoreModule` wraps the serializer in `AeadSerializer`. When changing the format, verify that existing sessions can still be read.
- `OnboardingDataStore` owns the flag that records whether onboarding has been shown. Changing its initial value affects which screen `:app` opens first.
