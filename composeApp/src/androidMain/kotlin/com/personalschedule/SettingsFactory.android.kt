package com.personalschedule

import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import android.app.Application

private lateinit var appContext: Application

fun initAppContext(app: Application) {
    appContext = app
}

actual fun createSettings(): Settings =
    SharedPreferencesSettings(
        appContext.getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
    )
