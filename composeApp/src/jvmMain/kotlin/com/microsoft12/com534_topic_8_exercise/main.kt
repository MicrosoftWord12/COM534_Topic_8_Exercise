package com.microsoft12.com534_topic_8_exercise

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "com534_topic_8_exercise",
    ) {
        App()
    }
}