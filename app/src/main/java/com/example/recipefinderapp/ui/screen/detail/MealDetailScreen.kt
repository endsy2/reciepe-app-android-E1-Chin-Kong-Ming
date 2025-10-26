@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.recipefinderapp.ui.screen.detail

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.recipefinderapp.ui.screen.component.InfoCard
import com.example.recipefinderapp.ui.screen.component.InstructionStep
import com.example.recipefinderapp.ui.screen.component.SectionHeader
import com.example.recipefinderapp.ui.screen.component.TipsCard

@Composable
fun MealDetailScreen(
    mealId: String,
    viewModel: MealDetailViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val meal by viewModel.meal.collectAsState()
    val isFavorite by viewModel.isFavorite.collectAsState()

    var favoritePressed by remember { mutableStateOf(false) }
    val favoriteScale by animateFloatAsState(
        targetValue = if (favoritePressed) 0.85f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "favoriteScale",
        finishedListener = { favoritePressed = false }
    )

    val favoriteColor by animateColorAsState(
        targetValue = if (isFavorite) Color(0xFFFF6B9D) else Color(0xFF636E72),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "favoriteColor"
    )

    LaunchedEffect(mealId) {
        viewModel.loadMealDetail(mealId)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        meal?.let { m ->
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                // Hero Image with Gradient Overlay
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    ) {
                        // Background Image
                        Image(
                            painter = rememberAsyncImagePainter(m.mealThumb),
                            contentDescription = m.meal,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        // Gradient Overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = 0.3f),
                                            Color.Transparent,
                                            Color.White
                                        ),
                                        startY = 0f,
                                        endY = 1200f
                                    )
                                )
                        )

                        // Back Button
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .padding(16.dp)
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.9f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF2D3436)
                            )
                        }
                    }
                }

                // Content Section
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = (-40).dp)
                            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                            .background(Color.White)
                            .padding(24.dp)
                    ) {
                        // Title
                        Text(
                            text = m.meal,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF2D3436),
                            lineHeight = 36.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Info Cards Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            InfoCard(
                                icon = Icons.Default.Restaurant,
                                label = "Category",
                                value = m.category,
                                color = Color(0xFFFF6B6B),
                                modifier = Modifier.weight(1f)
                            )
                            InfoCard(
                                icon = Icons.Default.LocationOn,
                                label = "Origin",
                                value = m.area,
                                color = Color(0xFF4ECDC4),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        // Instructions Section
                        SectionHeader(
                            title = "How to Cook",
                            emoji = "👨‍🍳"
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Instructions Card
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFFF8F9FA),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp)
                            ) {
                                // Parse instructions into steps if they contain numbers
                                val instructions = m.instructions
                                val steps = parseInstructions(instructions)

                                if (steps.size > 1) {
                                    steps.forEachIndexed { index, step ->
                                        InstructionStep(
                                            number = index + 1,
                                            text = step,
                                            isLast = index == steps.size - 1
                                        )
                                    }
                                } else {
                                    Text(
                                        text = instructions,
                                        fontSize = 15.sp,
                                        lineHeight = 24.sp,
                                        color = Color(0xFF2D3436)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Tips Section
                        TipsCard()

                        Spacer(modifier = Modifier.height(100.dp)) // Space for FAB
                    }
                }
            }

            // Floating Action Button (Favorite)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                FloatingActionButton(
                    onClick = {
                        favoritePressed = true
                        viewModel.toggleFavorite()
                    },
                    modifier = Modifier
                        .size(64.dp)
                        .scale(favoriteScale),
                    containerColor = Color.White,
                    elevation = FloatingActionButtonDefaults.elevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 12.dp
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = favoriteColor,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}

// Helper function to parse instructions into steps
fun parseInstructions(instructions: String): List<String> {
    // Try to split by common step indicators
    val stepPatterns = listOf(
        Regex("(?<=\\.)\\s+(?=[A-Z])"), // Split by periods followed by capital letters
        Regex("STEP \\d+:?", RegexOption.IGNORE_CASE),
        Regex("\\d+\\)"),
        Regex("\\d+\\."),
    )

    // Try each pattern
    for (pattern in stepPatterns) {
        val steps = instructions.split(pattern).map { it.trim() }.filter { it.isNotEmpty() }
        if (steps.size > 1) {
            return steps
        }
    }

    // If no pattern matches, split by sentences longer than 50 chars
    val sentences = instructions.split(". ").filter { it.length > 50 }
    if (sentences.size > 1) {
        return sentences
    }

    // Return as single instruction
    return listOf(instructions)
}