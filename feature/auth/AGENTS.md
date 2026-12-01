# `:feature:auth`

- Make sign-in changes in `SignInViewModel` and sign-up changes in `SignUpViewModel`. For one-time actions, check `SignInEffect` or `SignUpEffect`.
- When changing email verification, review `OtpScreenHost`, `OtpState`, and `OtpActions`. Check screen transitions against `SignInNavigation.kt`, `SignUpNavigation.kt`, and the authentication graph in `:app`.
