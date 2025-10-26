package com.example.recipefinderapp.ui.screen.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipefinderapp.ui.navigate.BottomNavItem

@Composable
fun AnimatedBottomNavItem(
    item: com.example.recipefinderapp.ui.navigate.BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    // Animations
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0.85f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "scale"
    )

    val iconSize by animateDpAsState(
        targetValue = if (isSelected) 28.dp else 24.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "iconSize"
    )

    // Color gradients for each item
    val gradientColors = when (item) {
        com.example.recipefinderapp.ui.navigate.BottomNavItem.Home -> listOf(Color(0xFFFF6B6B), Color(0xFFFFE66D))
        com.example.recipefinderapp.ui.navigate.BottomNavItem.Explore -> listOf(Color(0xFF4ECDC4), Color(0xFF44A08D))
        com.example.recipefinderapp.ui.navigate.BottomNavItem.Favourite -> listOf(Color(0xFFFF6B9D), Color(0xFFC06C84))
        BottomNavItem.Profile -> listOf(Color(0xFF667EEA), Color(0xFF764BA2))
        else -> listOf(Color(0xFF667EEA), Color(0xFF764BA2))
    }

    Column(
        modifier = Modifier
            .scale(scale)
            .width(70.dp)
            .height(56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon container with background
        Box(
            modifier = Modifier
                .size(if (isSelected) 48.dp else 40.dp)
                .clip(RoundedCornerShape(if (isSelected) 16.dp else 12.dp))
                .background(
                    if (isSelected) {
                        Brush.linearGradient(gradientColors)
                    } else {
                        Brush.linearGradient(
                            listOf(
                                Color.LightGray.copy(alpha = 0.1f),
                                Color.LightGray.copy(alpha = 0.05f)
                            )
                        )
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = onClick,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = if (isSelected) Color.White else Color.Gray,
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        // Label with animation
        AnimatedVisibility(
            visible = isSelected,
            enter = fadeIn(animationSpec = tween(300)) + expandVertically(),
            exit = fadeOut(animationSpec = tween(200)) + shrinkVertically()
        ) {
            Text(
                text = item.title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = gradientColors.first(),
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Dot indicator when not selected
        if (!isSelected) {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray.copy(alpha = 0.3f))
            )
        }
    }
}