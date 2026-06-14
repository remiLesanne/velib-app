package com.example.projetmobile.ui.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projetmobile.ui.detail.StationDetailScreen
import com.example.projetmobile.ui.favorites.FavoritesScreen
import com.example.projetmobile.ui.map.MapScreen
import com.example.projetmobile.ui.nearby.NearbyScreen
import com.example.projetmobile.ui.settings.SettingsScreen

@Composable
fun VelibNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    val topLevelRoutes = bottomNavItems.map { it.screen.route }
    val showBottomBar = currentRoute in topLevelRoutes

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.screen.route,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    // Revenir au start sans accumuler la pile
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Map.route,
            modifier = Modifier
        ) {
            composable(Screen.Map.route) {
                MapScreen(
                    innerPadding = innerPadding,
                    onStationClick = { stationId ->
                        navController.navigate(Screen.StationDetail.createRoute(stationId))
                    }
                )
            }
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    innerPadding = innerPadding,
                    onStationClick = { stationId ->
                        navController.navigate(Screen.StationDetail.createRoute(stationId))
                    }
                )
            }
            composable(Screen.Nearby.route) {
                NearbyScreen(
                    innerPadding = innerPadding,
                    onStationClick = { stationId ->
                        navController.navigate(Screen.StationDetail.createRoute(stationId))
                    }
                )
            }
            composable(Screen.Settings.route) {
                SettingsScreen(innerPadding = innerPadding)
            }
            composable(
                route = Screen.StationDetail.route,
                arguments = listOf(
                    navArgument("stationId") { type = NavType.LongType }
                )
            ) { backStackEntry ->
                val stationId = backStackEntry.arguments?.getLong("stationId") ?: return@composable
                StationDetailScreen(
                    stationId = stationId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
