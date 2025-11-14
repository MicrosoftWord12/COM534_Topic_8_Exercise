package com.microsoft12.com534_topic_8_exercise.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun StyledDropdownMenu(studentTypes: List<String>, onSelectedStudentType: (String) -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    var textBoxTitle by remember { mutableStateOf("Select Student Type") }

    Column {
        StyledTextBox(text = textBoxTitle, modifier = Modifier.clickable(true) {
                isExpanded = true
            },
            textColor = MaterialTheme.colorScheme.onPrimaryContainer
        )

        DropdownMenu(expanded = isExpanded, onDismissRequest = { isExpanded = false }) {
            studentTypes.forEach { type ->
                DropdownMenuItem(onClick = {
                        textBoxTitle = type
                        onSelectedStudentType(type)
                    if (type == "Select Student Type") {
                        onSelectedStudentType("Undergraduate")
                    }

                        isExpanded = false
                }) {
                    StyledTextBox(type, textColor = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }
}
