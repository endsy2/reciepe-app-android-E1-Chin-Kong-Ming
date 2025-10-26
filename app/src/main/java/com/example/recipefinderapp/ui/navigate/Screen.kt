package com.example.recipefinderapp.ui.navigate

import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screen(val route: String) {

    data object Home : Screen("home")
    data object Explore : Screen("explore")
    data object Favourite : Screen("favourite")

    data object Detail : Screen("detail/{mealId}") {
        const val routeWithArgs = "detail/{mealId}"

        val arguments = listOf(
            navArgument("mealId") { type = NavType.StringType }
        )

        fun createRoute(mealId: String) = "detail/$mealId"
    }
}