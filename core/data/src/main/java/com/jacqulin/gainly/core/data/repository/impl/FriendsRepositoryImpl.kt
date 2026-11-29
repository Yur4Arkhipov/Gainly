package com.jacqulin.gainly.core.data.repository.impl

import android.util.Log
import com.jacqulin.gainly.core.data.repository.api.FriendsRepository
import com.jacqulin.gainly.core.database.dao.FriendDao
import com.jacqulin.gainly.core.database.entity.FriendEntity
import com.jacqulin.gainly.core.database.entity.toDomain
import com.jacqulin.gainly.core.database.entity.toEntity
import com.jacqulin.gainly.core.model.Friend
import com.jacqulin.gainly.core.model.PendingUser
import com.jacqulin.gainly.core.model.User
import com.jacqulin.gainly.core.network.source.api.FriendsNetworkDataSource
import com.jacqulin.gainly.core.util.Result
import com.jacqulin.gainly.core.util.errors.AppError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class FriendsRepositoryImpl(
    private val network: FriendsNetworkDataSource,
    private val friendDao: FriendDao
) : FriendsRepository {

    override suspend fun getFriends(accessToken: String): Result<List<Friend>, AppError> {
        return network.getFriends(accessToken)
    }

    override suspend fun getUsers(accessToken: String, nickname: String): Result<List<User>, AppError> {
        return network.getUsers(accessToken, nickname)
    }

    override suspend fun sendFriendship(accessToken: String, nickname: String): Result<Unit, AppError> {
        return network.sendFriendship(accessToken, nickname)
    }

    override suspend fun getPendingUsers(accessToken: String): Result<List<PendingUser>, AppError> {
        return network.getPendingUsers(accessToken)
    }

    override suspend fun respondForPendingUser(
        accessToken: String,
        friendshipId: String,
        accept: Boolean
    ): Result<Unit, AppError> {
        return network.respondForPendingUser(accessToken, friendshipId, accept)
    }

    // Offline-first methods

    override suspend fun saveFriendsLocal(friends: List<Friend>) {
        val entities = friends.map { friend ->
            FriendEntity(
                userId = friend.userId,
                username = friend.username,
                registrationDate = friend.registrationDate
            )
        }
        friendDao.insertFriends(entities)
    }

    override fun observeFriends(query: String): Flow<List<Friend>> {
        Log.d("FriendsRepository", "observeFriends called")
        return friendDao.observeFriends(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun syncFriends(remote: List<Friend>) {
        val local = friendDao.getAllFriendsOnce()

        val localMap = local.associateBy { it.userId }
        val remoteMap = remote.associateBy { it.userId }

        val toUpsert = remote.filter { remoteFriend ->
            val localFriend = localMap[remoteFriend.userId]
            localFriend == null || localFriend != remoteFriend.toEntity()
        }

        val toDeleteIds = local
            .filter { it.userId !in remoteMap.keys }
            .map { it.userId }

        if (toUpsert.isNotEmpty()) {
            friendDao.insertFriends(toUpsert.map { it.toEntity() })
        }

        if (toDeleteIds.isNotEmpty()) {
            friendDao.deleteFriendsByIds(toDeleteIds)
        }
    }
}
