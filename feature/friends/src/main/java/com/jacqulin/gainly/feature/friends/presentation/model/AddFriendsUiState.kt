package com.jacqulin.gainly.feature.friends.presentation.model

import com.jacqulin.gainly.core.model.User

data class AddFriendsUiState(
    val searchQuery: String = "",
    val searchResult: List<User> = emptyList(),
    val pendingUsers: List<User> = emptyList(),
    val isSearching: Boolean = false,
//    val isLoading: Boolean = false,
//    val errorMessage: String? = null
)