package com.jacqulin.gainly.core.network.source.impl

import com.jacqulin.gainly.core.model.Friend
import com.jacqulin.gainly.core.model.PendingUser
import com.jacqulin.gainly.core.model.User
import com.jacqulin.gainly.core.network.dto.friends.toDomain
import com.jacqulin.gainly.core.network.service.FriendsApiService
import com.jacqulin.gainly.core.network.source.api.FriendsNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import com.jacqulin.gainly.core.util.errors.ErrorHandler
import javax.inject.Inject

internal class FriendsNetworkDataSourceImpl @Inject constructor(
    private val api: FriendsApiService
): FriendsNetworkDataSource {

    override suspend fun getFriends(accessToken: String): Result<List<Friend>, AppError> {
        return try {
            val response = api.getFriends("Bearer $accessToken")
            Result.Success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun getUsers(accessToken: String, nickname: String): Result<List<User>, AppError> {
        return try {
            val response = api.getUsers(
                accessToken = "Bearer $accessToken",
                nickname = nickname
            )
            Result.Success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun sendFriendship(accessToken: String, nickname: String): Result<Unit, AppError> {
        return try {
            api.sendFriendshipRequest(
                accessToken = "Bearer $accessToken",
                nickname = nickname
            )
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun getPendingUsers(accessToken: String): Result<List<PendingUser>, AppError> {
        return try {
            val response = api.getPendingUsers("Bearer $accessToken")
            Result.Success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }

    override suspend fun respondForPendingUser(
        accessToken: String,
        friendshipId: String,
        accept: Boolean
    ): Result<Unit, AppError> {
        return try {
            api.respondForPendingUser(
                accessToken = "Bearer $accessToken",
                friendshipId = friendshipId,
                accept = accept
            )
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(ErrorHandler.mapAppError(e))
        }
    }
}
