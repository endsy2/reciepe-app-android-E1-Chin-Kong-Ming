package com.example.recipefinderapp.ui.screen.onboarding

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipefinderapp.R
import com.example.recipefinderapp.ui.screen.component.PageContent
import com.example.recipefinderapp.ui.screen.component.PageIndicator
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.sin

data class OnboardingPage(
    val emoji: String,
    val title: String,
    val description: String,
    val colorStart: Color,
    val colorEnd: Color
)

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onContinueClick: () -> Unit
) {
    var currentPage by remember { mutableStateOf(0) }
    var offsetX by remember { mutableStateOf(0f) }

    val pages = remember {
        listOf(
            OnboardingPage(
                emoji = "🍳",
                title = "Cook Like a Chef",
                description = "Discover thousands of recipes from around the world",
                colorStart = Color(0xFFFF6B6B),
                colorEnd = Color(0xFFFFE66D)
            ),
            OnboardingPage(
                emoji = "🌮",
                title = "Explore Cuisines",
                description = "From Italian pasta to Japanese sushi, find it all",
                colorStart = Color(0xFF4ECDC4),
                colorEnd = Color(0xFF44A08D)
            ),
            OnboardingPage(
                emoji = "❤️",
                title = "Save Favorites",
                description = "Keep your loved recipes in one place and cook anytime",
                colorStart = Color(0xFFFF6B9D),
                colorEnd = Color(0xFFC06C84)
            )
        )
    }

    // Animated background particles
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val particleOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        pages[currentPage].colorStart.copy(alpha = 0.3f),
                        pages[currentPage].colorEnd.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
    ) {
        // Animated background particles
        AnimatedBackgroundParticles(particleOffset)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (abs(offsetX) > 100) {
                                if (offsetX > 0 && currentPage > 0) {
                                    currentPage--
                                } else if (offsetX < 0 && currentPage < pages.size - 1) {
                                    currentPage++
                                }
                            }
                            offsetX = 0f
                        },
                        onHorizontalDrag = { _, dragAmount ->
                            offsetX += dragAmount
                        }
                    )
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            // Animated Page Content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                pages.forEachIndexed { index, page ->
                    if (currentPage == index) {
                        PageContent(page = page, key = index)
                    }
                }
            }

            // Page Indicators
            Row(
                modifier = Modifier.padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pages.indices.forEach { index ->
                    PageIndicator(
                        isSelected = currentPage == index,
                        color = pages[currentPage].colorStart
                    )
                }
            }

            // Action Buttons
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .padding(bottom = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (currentPage == pages.size - 1) {
                    // Final page - Show Get Started button
                    Button(
                        onClick = {
                            viewModel.completeOnboarding()
                            onContinueClick()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = pages[currentPage].colorStart
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 12.dp
                        )
                    ) {
                        Text(
                            "Let's Cook! 🚀",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    // Show Next button
                    Button(
                        onClick = { currentPage++ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = pages[currentPage].colorStart
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 12.dp
                        )
                    ) {
                        Text(
                            "Next",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Skip button
                TextButton(
                    onClick = {
                        viewModel.completeOnboarding()
                        onContinueClick()
                    }
                ) {
                    Text(
                        "Skip",
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}





@Composable
fun AnimatedBackgroundParticles(offset: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val particles = 15
        for (i in 0 until particles) {
            val angle = (offset + i * (360f / particles)) * Math.PI / 180
            val radius = size.minDimension * 0.4f
            val x = size.width / 2 + (radius * kotlin.math.cos(angle)).toFloat()
            val y = size.height / 2 + (radius * kotlin.math.sin(angle)).toFloat()

            drawCircle(
                color = Color.White.copy(alpha = 0.1f),
                radius = 4f + (sin(angle.toFloat()) * 2),
                center = Offset(x, y)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun OnboardingScreenPreview() {
    MaterialTheme {
        OnboardingScreen(
            viewModel = OnboardingViewModel(),
            onContinueClick = {}
        )
    }
}