package com.jacqulin.gainly.core.domain.usecase.friends

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetPendingUsersCountUseCase @Inject constructor(
    private val tokenStorage: TokenStorage,
    private val friendsRepository: FriendsRepository
) {
    suspend operator fun invoke(): Result<Int, AppError> {
        val accessToken = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return when (val result = friendsRepository.getPendingUsers(accessToken)) {
            is Result.Success -> Result.Success(result.data.size)
            is Result.Error -> result
        }
    }
}
