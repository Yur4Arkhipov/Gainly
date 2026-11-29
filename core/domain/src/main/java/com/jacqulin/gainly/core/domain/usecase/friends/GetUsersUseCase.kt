package com.jacqulin.gainly.core.domain.usecase.friends

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.model.User
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val tokenStorage: TokenStorage,
    private val repository: FriendsRepository
) {
    suspend operator fun invoke(query: String): Result<List<User>, AppError> {
        val token = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return repository.getUsers(token, query)
    }
}
