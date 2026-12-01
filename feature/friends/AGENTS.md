# `:feature:friends`

- Choose the screen that matches the flow. `FriendsViewModel` handles the friends list, `AddFriendsViewModel` handles search and friend requests, and `FriendWorkoutsViewModel` handles the selected friend's workouts.
- When changing navigation to a friend's workouts, check the arguments in `FriendWorkoutsNavigation.kt` and how the screen uses them. The workout list's loading state is defined separately in `WorkoutsState.kt`.
