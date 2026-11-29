package com.jacqulin.gainly.core.domain.usecase.friends

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.model.User
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetPendingFriendRequestsUseCase @Inject constructor(
    private val repository: FriendsRepository,
    private val tokenStorage: TokenStorage,
) {
    suspend operator fun invoke(): Result<List<User>, AppError> {
        val token = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return when (val result = repository.getPendingUsers(token)) {
            is Result.Success -> {
                val users = result.data.map { pendingUser ->
                    User(
                        userId = pendingUser.fromUserId,
                        username = pendingUser.fromUsername,
                        registrationDate = "",
                        isRequestSent = false,
                        friendshipId = pendingUser.friendshipId
                    )
                }

                Result.Success(users)
            }

            is Result.Error -> {
                Result.Error(result.error)
            }
        }
    }
}
