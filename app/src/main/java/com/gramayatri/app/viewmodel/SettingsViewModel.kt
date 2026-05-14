package com.gramayatri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.gramayatri.app.utils.Prefs

class SettingsViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = Prefs(app)

    private val _darkMode = MutableLiveData(prefs.isDarkModeEnabled())
    val darkMode: LiveData<Boolean> = _darkMode

    fun setDarkMode(enabled: Boolean) {
        prefs.setDarkModeEnabled(enabled)
        _darkMode.value = enabled
    }
}

