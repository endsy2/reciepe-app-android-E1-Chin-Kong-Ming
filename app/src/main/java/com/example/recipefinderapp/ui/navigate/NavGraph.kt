package com.example.recipefinderapp.ui.navigate

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.recipefinderapp.ui.screen.explore.ExploreScreen
import com.example.recipefinderapp.ui.screen.favourite.FavouriteScreen
import com.example.recipefinderapp.ui.screen.detail.MealDetailScreen
import com.example.recipefinderapp.ui.screen.onboarding.OnboardingScreen
import com.example.recipefinderapp.ui.screen.onboarding.OnboardingViewModel
import com.example.recipefinderapp.screens.home.HomeScreen
import com.example.recipefinderapp.ui.screen.home.HomeViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.recipefinderapp.ui.screen.component.CreativeBottomNavigationBar
import com.example.recipefinderapp.ui.screen.component.ProfilePlaceholderScreen

@Composable
fun NavGraph(navController: NavHostController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Explore,
        BottomNavItem.Favourite,
        BottomNavItem.Profile
    )

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStackEntry?.destination

    // Animation for bottom bar entrance
    val showBottomBar = shouldShowBottomBar(currentDestination)

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically(
                    initialOffsetY = { it },
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                ) + fadeIn(),
                exit = slideOutVertically(
                    targetOffsetY = { it },
                    animationSpec = tween(300)
                ) + fadeOut()
            ) {
                CreativeBottomNavigationBar (
                    items = items,
                    currentDestination = currentDestination,
                    onItemClick = { item ->
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = "onboarding",
                modifier = Modifier.padding(padding),
                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { 1000 },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeIn(animationSpec = tween(300))
                },
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -1000 },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeOut(animationSpec = tween(300))
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -1000 },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeIn(animationSpec = tween(300))
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { 1000 },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeOut(animationSpec = tween(300))
                }
            ) {
                // Onboarding
                composable("onboarding") {
                    val onboardingViewModel: OnboardingViewModel = hiltViewModel()
                    OnboardingScreen(
                        viewModel = onboardingViewModel,
                        onContinueClick = {
                            navController.navigate(BottomNavItem.Home.route) {
                                popUpTo("onboarding") { inclusive = true }
                            }
                        }
                    )
                }

                // Home
                composable(BottomNavItem.Home.route) {
                    val homeViewModel: HomeViewModel = hiltViewModel()
                    HomeScreen(
                        viewModel = homeViewModel,
                        onNavigateToExplore = { navController.navigate(BottomNavItem.Explore.route) },
                        onNavigateToDetail = { mealId ->
                            navController.navigate("detail/$mealId")
                        },
                        onNavigateToFavourite = { navController.navigate(BottomNavItem.Favourite.route) }
                    )
                }

                // Explore
                composable(BottomNavItem.Explore.route) {
                    ExploreScreen(
                        onNavigateToDetail = { mealId ->
                            navController.navigate("detail/$mealId")
                        }
                    )
                }

                // Favourite
                composable(BottomNavItem.Favourite.route) {
                    FavouriteScreen(
                        onNavigateToDetail = { mealId ->
                            navController.navigate("detail/$mealId")
                        }
                    )
                }

                // Profile
                composable(BottomNavItem.Profile.route) {
                    ProfilePlaceholderScreen()
                }

                // Detail
                composable("detail/{mealId}") { backStackEntry ->
                    val mealId = backStackEntry.arguments?.getString("mealId") ?: ""
                    MealDetailScreen(
                        mealId = mealId,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

private fun shouldShowBottomBar(destination: NavDestination?): Boolean {
    val routesWithBottomBar = listOf(
        BottomNavItem.Home.route,
        BottomNavItem.Explore.route,
        BottomNavItem.Favourite.route,
        BottomNavItem.Profile.route
    )
    return routesWithBottomBar.contains(destination?.route)
}