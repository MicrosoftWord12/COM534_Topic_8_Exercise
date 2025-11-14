package com.microsoft12.com534_topic_8_exercise.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.microsoft12.com534_topic_8_exercise.code.Masters
import com.microsoft12.com534_topic_8_exercise.code.Undergraduate
import com.microsoft12.com534_topic_8_exercise.code.base.Student
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledDropdownMenu
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledTextBox
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledTextField

@Composable
fun CreateStudent(studentTypes: MutableList<String>, onCreateStudent: (Student) -> Unit) {
    var id by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var mark by remember { mutableStateOf<Int>(0) }
    var studentType by remember { mutableStateOf("") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        StyledTextField("Enter ID", id, onValueChange = { id = it })
        StyledTextField("Enter Name", name, onValueChange = { name = it })
        StyledTextField("Enter Course", course, onValueChange = { course = it })
        StyledTextField("Enter Mark", course, onValueChange = { mark = it.toInt() })

        StyledDropdownMenu(studentTypes, onSelectedStudentType = {
            studentType = it
        })



        Button(onClick = {
            val newStudent = if(studentType == "Undergraduate") {
                Undergraduate(id, name, course)
            } else {
                Masters(id, name, course)
            }
            newStudent.mark = mark

            onCreateStudent(newStudent) }) {
            StyledTextBox("Create Student")
        }
    }
}