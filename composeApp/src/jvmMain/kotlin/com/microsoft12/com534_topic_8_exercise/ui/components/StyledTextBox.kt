package com.microsoft12.com534_topic_8_exercise.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun StyledTextBox(text: String, modifier: Modifier = Modifier, textColor: Color = MaterialTheme.colorScheme.onPrimary) {
    Text(text = text, fontStyle = MaterialTheme.typography.bodyMedium.fontStyle, modifier = modifier, color = textColor)
}