package com.jacqulin.gainly.core.domain.usecase.friends

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.model.Friend
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetFriendsUseCase @Inject constructor(
    private val friendsRepository: FriendsRepository,
    val tokenStorage: TokenStorage
) {
    suspend operator fun invoke(): Result<List<Friend>, AppError> {
        val accessToken = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return friendsRepository.getFriends(accessToken)
    }
}
