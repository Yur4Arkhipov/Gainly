package com.jacqulin.gainly.core.domain.usecase.profile

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.UserProfileRepository
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class DeleteAccountUseCase @Inject constructor(
    private val profileRepository: UserProfileRepository,
    private val tokenStorage: TokenStorage
) {
    suspend operator fun invoke(email: String): Result<Unit, AppError> {
        val accessToken = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return profileRepository.deleteUser(
            accessToken = "Bearer $accessToken",
            email = email
        )
    }
}
