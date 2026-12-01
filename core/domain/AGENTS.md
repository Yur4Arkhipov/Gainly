# `:core:domain`

- For authentication and workout creation, follow the existing interface and implementation pairs. When adding an implementation, check its binding in `UseCaseModule`.
- For friends and workout history, follow the neighboring use case classes. Their repository contracts live in `:core:data` and their shared models in `:core:model`.
