package com.jacqulin.gainly.core.data.repository.api

import com.jacqulin.gainly.core.model.Friend
import com.jacqulin.gainly.core.model.PendingUser
import com.jacqulin.gainly.core.model.User
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.Flow

interface FriendsRepository {
    suspend fun getFriends(accessToken: String): Result<List<Friend>, AppError>

    suspend fun getUsers(
        accessToken: String,
        nickname: String
    ): Result<List<User>, AppError>

    suspend fun sendFriendship(
        accessToken: String,
        nickname: String
    ): Result<Unit, AppError>

    suspend fun getPendingUsers(
        accessToken: String
    ): Result<List<PendingUser>, AppError>

    suspend fun respondForPendingUser(
        accessToken: String,
        friendshipId: String,
        accept: Boolean
    ): Result<Unit, AppError>

    // Offline-first methods
    suspend fun saveFriendsLocal(friends: List<Friend>)
    fun observeFriends(query: String): Flow<List<Friend>>
    suspend fun syncFriends(remote: List<Friend>)
}
