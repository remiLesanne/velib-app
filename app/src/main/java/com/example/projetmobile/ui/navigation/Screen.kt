package com.example.projetmobile.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    data object Map : Screen("map")
    data object Favorites : Screen("favorites")
    data object Nearby : Screen("nearby")
    data object Settings : Screen("settings")
    data object StationDetail : Screen("station/{stationId}") {
        fun createRoute(stationId: Long) = "station/$stationId"
    }
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Map, "Carte", Icons.Default.Map),
    BottomNavItem(Screen.Favorites, "Favoris", Icons.Default.Favorite),
    BottomNavItem(Screen.Nearby, "Proches", Icons.Default.NearMe),
    BottomNavItem(Screen.Settings, "Réglages", Icons.Default.Settings)
)
