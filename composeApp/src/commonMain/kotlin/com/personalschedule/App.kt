package com.personalschedule

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.personalschedule.model.ScheduleConfig
import com.personalschedule.resources.Res
import com.personalschedule.ui.ScheduleScreen
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

private const val KEY_DARK_MODE = "dark_mode"

@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
    val settings = remember { createSettings() }
    var config by remember { mutableStateOf<ScheduleConfig?>(null) }
    var darkMode by remember { mutableStateOf(settings.getBoolean(KEY_DARK_MODE, false)) }

    LaunchedEffect(Unit) {
        val jsonString = Res.readBytes("files/schedule_config.json").decodeToString()
        config = Json.decodeFromString(jsonString)
    }

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme() else lightColorScheme()
    ) {
        config?.let {
            ScheduleScreen(
                config = it,
                darkMode = darkMode,
                onToggleDarkMode = {
                    darkMode = !darkMode
                    settings.putBoolean(KEY_DARK_MODE, darkMode)
                }
            )
        } ?: Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}
