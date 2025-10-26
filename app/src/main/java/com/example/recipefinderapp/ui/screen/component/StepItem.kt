package com.example.recipefinderapp.ui.screen.detail.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StepItem(stepNumber: Int, stepText: String) {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(text = "Step $stepNumber", style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = stepText, style = MaterialTheme.typography.bodyMedium)
    }
}
