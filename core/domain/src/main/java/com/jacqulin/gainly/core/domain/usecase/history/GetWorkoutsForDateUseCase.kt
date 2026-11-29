package com.jacqulin.gainly.core.domain.usecase.history

import com.jacqulin.gainly.core.data.auth.TokenStorage
import com.jacqulin.gainly.core.data.repository.api.WorkoutRepository
import com.jacqulin.gainly.core.model.Workout
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.firstOrNull
import java.time.LocalDate
import javax.inject.Inject

class GetWorkoutsForDateUseCase @Inject constructor(
    val repository: WorkoutRepository,
    val tokenStorage: TokenStorage
) {
    suspend operator fun invoke(date: LocalDate): Result<List<Workout>, AppError> {
        val accessToken = tokenStorage.tokens.firstOrNull()?.accessToken
            ?: return Result.Error(
                AppError.LocalError(AppError.Local.TOKEN_NOT_FOUND)
            )

        return repository.getWorkoutHistory(
            accessToken = "Bearer $accessToken",
            from = date.minusDays(0).toString(),
            to = date.plusDays(1).toString(),
            last = 20
        )
    }
}
