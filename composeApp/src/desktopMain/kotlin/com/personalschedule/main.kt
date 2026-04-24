package com.personalschedule

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Minha Agenda Pessoal",
        icon = painterResource("icon.png"),
        state = rememberWindowState(width = 480.dp, height = 700.dp)
    ) {
        App()
    }
}
