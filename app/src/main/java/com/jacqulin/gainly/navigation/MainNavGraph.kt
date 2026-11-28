package com.jacqulin.gainly.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import com.jacquin.gainly.feature.profile.navigation.accountSettingsScreen
import com.jacquin.gainly.feature.profile.navigation.navigateToAccountSettings
import com.jacquin.gainly.feature.profile.navigation.profileSection
import com.jacqulin.gainly.feature.friends.navigation.addFriendsScreen
import com.jacqulin.gainly.feature.friends.navigation.FriendsBaseRoute
import com.jacqulin.gainly.feature.friends.navigation.friendsSection
import com.jacqulin.gainly.feature.friends.navigation.friendWorkoutsScreen
import com.jacqulin.gainly.feature.friends.navigation.navigateToAddFriends
import com.jacqulin.gainly.feature.friends.navigation.navigateToFriendWorkouts
import com.jacqulin.gainly.feature.history.navigation.historySection
import com.jacqulin.gainly.feature.home.navigation.homeSection
import com.jacqulin.gainly.feature.workout.navigation.workoutSection
import com.jacqulin.gainly.mainapp.AppState

@Composable
fun MainNavHost(
    appState: AppState,
    modifier: Modifier = Modifier
) {
    val navController = appState.navController
    NavHost(
        navController = navController,
        startDestination = FriendsBaseRoute,
        modifier = modifier
    ) {
        homeSection {

        }

        friendsSection(
            onAddFriendsClick = navController::navigateToAddFriends,
            onFriendClick = { username ->
                navController.navigateToFriendWorkouts(username)
            }
        ) {
            addFriendsScreen(
                onBackClick = navController::popBackStack
            )
            friendWorkoutsScreen(
                onBackClick = navController::popBackStack
            )
        }

        historySection {

        }

        profileSection(
            onNavigateToAccountSettings = navController::navigateToAccountSettings
        ) {
            accountSettingsScreen(
                onBackClick = navController::popBackStack
            )
        }

        workoutSection(
            onBackClick = { navController.popBackStack() }
        )
    }
}
