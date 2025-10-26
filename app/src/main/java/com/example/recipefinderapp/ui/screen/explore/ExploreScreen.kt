package com.example.recipefinderapp.ui.screen.explore

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.remote.ApiCategoryResponse
import com.example.recipefinderapp.ui.screen.component.CreativeCategoryChip
import com.example.recipefinderapp.ui.screen.component.CreativeMealCard
import com.example.recipefinderapp.ui.screen.component.EmptyStateView
import com.example.recipefinderapp.ui.screen.component.ExploreHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    viewModel: ExploreViewModel = hiltViewModel(),
    onNavigateToDetail: (String) -> Unit,
) {
    val meals by viewModel.meals.collectAsState()
    val categories by viewModel.categories.collectAsState()
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var isSearchActive by remember { mutableStateOf(false) }

    // Animated background
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val animatedOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gradient"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4ECDC4).copy(alpha = 0.1f + animatedOffset * 0.1f),
                        Color(0xFF44A08D).copy(alpha = 0.05f),
                        Color.White
                    )
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Creative Header
            ExploreHeader (
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                isSearchActive = isSearchActive,
                onSearchActiveChange = { isSearchActive = it }
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                // Category Pills Section
                item {
                    Column(modifier = Modifier.padding(vertical = 16.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Browse Categories",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF2D3436)
                                )
                                Text(
                                    text = "${categories.size} cuisines to explore",
                                    fontSize = 13.sp,
                                    color = Color(0xFF636E72),
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }

                            // Clear filter button
                            if (selectedCategory != null) {
                                TextButton(
                                    onClick = {
                                        selectedCategory = null
                                        viewModel.getMealsByCategory("")
                                    }
                                ) {
                                    Text(
                                        "Clear",
                                        color = Color(0xFF4ECDC4),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }

                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(categories) { category ->
                                CreativeCategoryChip (
                                    category = category,
                                    isSelected = category.category == selectedCategory,
                                    onClick = {
                                        selectedCategory = if (selectedCategory == category.category) {
                                            null
                                        } else {
                                            category.category
                                        }
                                        viewModel.getMealsByCategory(category.category)
                                    }
                                )
                            }
                        }
                    }
                }

                // Meals Section Header
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = if (selectedCategory != null) "$selectedCategory Meals" else "All Meals",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2D3436)
                            )
                            Text(
                                text = "${meals.size} recipes found",
                                fontSize = 12.sp,
                                color = Color(0xFF636E72),
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }

                // Meals Grid
                items(meals.chunked(2)) { rowMeals ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowMeals.forEach { meal ->
                            Box(modifier = Modifier.weight(1f)) {
                                CreativeMealCard (
                                    meal = meal,
                                    onClick = { onNavigateToDetail(meal.id) }
                                )
                            }
                        }
                        // Fill remaining space if odd number
                        if (rowMeals.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Empty state
                if (meals.isEmpty()) {
                    item {
                        EmptyStateView(selectedCategory = selectedCategory)
                    }
                }
            }
        }
    }
}

// Helper function to get emoji for categories
fun getCategoryEmoji(category: String): String {
    return when (category.lowercase()) {
        "beef" -> "🥩"
        "chicken" -> "🍗"
        "dessert" -> "🍰"
        "lamb" -> "🐑"
        "miscellaneous" -> "🍴"
        "pasta" -> "🍝"
        "pork" -> "🥓"
        "seafood" -> "🦐"
        "side" -> "🥗"
        "starter" -> "🥙"
        "vegan" -> "🌱"
        "vegetarian" -> "🥕"
        "breakfast" -> "🍳"
        "goat" -> "🐐"
        else -> "🍽️"
    }
}