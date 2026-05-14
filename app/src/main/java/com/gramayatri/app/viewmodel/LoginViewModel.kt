package com.gramayatri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.gramayatri.app.utils.Prefs

class LoginViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = Prefs(app)

    private val _isLoggedIn = MutableLiveData(prefs.isLoggedIn())
    val isLoggedIn: LiveData<Boolean> = _isLoggedIn

    fun login(name: String, village: String): Boolean {
        val n = name.trim()
        val v = village.trim()
        if (n.isBlank() || v.isBlank()) return false
        prefs.saveUser(n, v)
        _isLoggedIn.value = true
        return true
    }
}

