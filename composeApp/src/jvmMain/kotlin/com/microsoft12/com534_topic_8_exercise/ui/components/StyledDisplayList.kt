package com.microsoft12.com534_topic_8_exercise.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.microsoft12.com534_topic_8_exercise.code.base.Student

@Composable
fun StyledDisplayList(list: List<Student>) {
    list.forEach {
        StyledTextBox(it.toString(), textColor = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}