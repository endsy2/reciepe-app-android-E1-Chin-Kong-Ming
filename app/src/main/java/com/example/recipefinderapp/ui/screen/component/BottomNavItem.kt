package com.example.recipefinderapp.ui.navigate

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem("home", "Home", Icons.Filled.Home)
    object Explore : BottomNavItem("explore", "Explore", Icons.Filled.Explore)
    object Favourite : BottomNavItem("favourite", "Favourite", Icons.Filled.Favorite)
    object Profile : BottomNavItem("profile", "Profile", Icons.Filled.Person)
}
