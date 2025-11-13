package com.microsoft12.com534_topic_8_exercise.ui.components

import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable


@Composable
fun StyledTextField(textBoxTitle: String, value: String, onValueChange: (String) -> Unit) {
    StyledTextBox(text = textBoxTitle, textColor = MaterialTheme.colorScheme.onPrimaryContainer)
    TextField(value = value, onValueChange = onValueChange, singleLine = true)
}