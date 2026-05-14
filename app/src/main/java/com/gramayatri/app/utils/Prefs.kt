package com.gramayatri.app.utils

import android.content.Context
import androidx.core.content.edit

class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("grama_yatri_prefs", Context.MODE_PRIVATE)

    fun getUserName(): String? = sp.getString(KEY_NAME, null)
    fun getUserVillage(): String? = sp.getString(KEY_VILLAGE, null)
    fun isLoggedIn(): Boolean = !getUserName().isNullOrBlank() && !getUserVillage().isNullOrBlank()

    fun saveUser(name: String, village: String) {
        sp.edit {
            putString(KEY_NAME, name.trim())
            putString(KEY_VILLAGE, village.trim())
        }
    }

    fun clearUser() {
        sp.edit {
            remove(KEY_NAME)
            remove(KEY_VILLAGE)
        }
    }

    fun isDarkModeEnabled(): Boolean = sp.getBoolean(KEY_DARK_MODE, false)
    fun setDarkModeEnabled(enabled: Boolean) {
        sp.edit { putBoolean(KEY_DARK_MODE, enabled) }
    }

    companion object {
        private const val KEY_NAME = "user_name"
        private const val KEY_VILLAGE = "user_village"
        private const val KEY_DARK_MODE = "dark_mode"
    }
}

