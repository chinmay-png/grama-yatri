package com.gramayatri.app

import android.app.Application
import com.google.firebase.database.FirebaseDatabase
import com.gramayatri.app.utils.AppTheme

class GramaYatriApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppTheme.applyFromPrefs(this)
        FirebaseDatabase.getInstance().setPersistenceEnabled(true)
    }
}

