package com.jacqulin.gainly.core.domain.usecase.friends

import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.model.Friend
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveFriendsUseCase @Inject constructor(
    private val repository: FriendsRepository
) {
    operator fun invoke(query: String): Flow<List<Friend>> {
        return repository.observeFriends(query)
    }
}
