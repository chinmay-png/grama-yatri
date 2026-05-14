package com.gramayatri.app.utils

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

object AppTheme {
    fun applyFromPrefs(context: Context) {
        val prefs = Prefs(context)
        AppCompatDelegate.setDefaultNightMode(
            if (prefs.isDarkModeEnabled()) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}

