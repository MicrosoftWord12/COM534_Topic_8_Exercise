package com.microsoft12.com534_topic_8_exercise.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledTextBox
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledTextField

@Composable
fun SearchByCourse(onSearchByCourse: (String) -> Unit, onSearchByCourseClear: (Boolean) -> Unit) {

    var course by remember { mutableStateOf("") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        StyledTextField("Enter Course", course, onValueChange = { course = it })

        Button(onClick = { onSearchByCourse(course) }) {
            StyledTextBox("Search for Student by Course")
        }

        Button(onClick = { onSearchByCourseClear(true) }) {
            StyledTextBox("Clear Search")
        }
    }


}