package com.microsoft12.com534_topic_8_exercise

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.microsoft12.com534_topic_8_exercise.code.Undergraduate
import com.microsoft12.com534_topic_8_exercise.code.University
import com.microsoft12.com534_topic_8_exercise.code.base.Student
import com.microsoft12.com534_topic_8_exercise.ui.CreateStudent
import com.microsoft12.com534_topic_8_exercise.ui.SearchByCourse
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledDisplayList
import com.microsoft12.com534_topic_8_exercise.ui.components.StyledTextBox
import com.microsoft12.com534_topic_8_exercise.ui.utils.DarkTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
@Preview
fun App() {
    val University = University()
    val studentsList = remember { mutableStateListOf<Student>()}

    var createStudentOpen by remember { mutableStateOf(false) }
    var searchStudentOpen by remember { mutableStateOf(false) }
    val studentTypes = mutableListOf("Undergraduate", "Masters")


    DarkTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Row {
                        Button(onClick = { createStudentOpen = !createStudentOpen }, enabled = !searchStudentOpen, modifier = Modifier.padding(all = 10.dp)) {
                            StyledTextBox("Create Student", textColor = MaterialTheme.colorScheme.onPrimary)
                        }

                        Button(onClick = { searchStudentOpen = !searchStudentOpen }, enabled = !createStudentOpen, modifier = Modifier.padding(all = 10.dp)) {
                            StyledTextBox("Search Student", textColor = MaterialTheme.colorScheme.onPrimary)
                        }
                    }

                    AnimatedVisibility(visible = createStudentOpen) {
                        CreateStudent(studentTypes = studentTypes,  onCreateStudent = {student ->
                            // This just feels wrong
                            // students.add(Undergraduate(studentId, studentName, studentCourse))
                            University.addStudent(student)

                            studentsList.clear()
                            studentsList.addAll(University.studentList)
                        })
                    }

                    AnimatedVisibility(visible = searchStudentOpen) {
                        // Search For Student Stuff Here
                        SearchByCourse(
                            onSearchByCourse = { course ->
                                studentsList.clear()
                                for (student in University.studentList) {
                                    if (student.course == course) {
                                        studentsList.add(student)
                                    }
                                }
                            },

                            onSearchByCourseClear = {
                                studentsList.clear()
                                studentsList.addAll(University.studentList)
                            }
                        )
                    }

                    StyledDisplayList(studentsList.toList())
                }
            }
        }
    }
}