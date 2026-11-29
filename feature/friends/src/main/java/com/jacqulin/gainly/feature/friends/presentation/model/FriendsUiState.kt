package com.jacqulin.gainly.feature.friends.presentation.model

import com.jacqulin.gainly.core.model.Friend

data class FriendsUiState(
    val searchQuery: String = "",
    val pendingUsersCount: Int = 0,
    val friends: List<Friend> = emptyList(),
    val isLoading: Boolean = false,
)
