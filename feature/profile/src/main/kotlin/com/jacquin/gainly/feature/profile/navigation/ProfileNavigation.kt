package com.jacquin.gainly.feature.profile.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.jacquin.gainly.feature.profile.presentation.screens.AccountSettingsScreenRoute
import com.jacquin.gainly.feature.profile.presentation.screens.ProfileScreenRoute
import kotlinx.serialization.Serializable

@Serializable
data object ProfileRoute
@Serializable
data object ProfileBaseRoute

@Serializable
data object AccountSettingsRoute

fun NavController.navigateToProfile(navOptions: NavOptions) = navigate(route = ProfileRoute, navOptions)

fun NavController.navigateToAccountSettings() = navigate(route = AccountSettingsRoute)

fun NavGraphBuilder.profileSection(
    onNavigateToAccountSettings: () -> Unit,
    profileDestinations: NavGraphBuilder.() -> Unit
) {
    navigation<ProfileBaseRoute>(startDestination = ProfileRoute) {
        composable<ProfileRoute> {
            ProfileScreenRoute(
                onAccountSettingsClick = onNavigateToAccountSettings
            )
        }
        profileDestinations()
    }
}

fun NavGraphBuilder.accountSettingsScreen(
    onBackClick: () -> Unit,
) {
    composable<AccountSettingsRoute> {
        AccountSettingsScreenRoute(
            onBackClick = onBackClick
        )
    }
}
