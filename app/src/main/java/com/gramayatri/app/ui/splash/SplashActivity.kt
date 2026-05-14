package com.gramayatri.app.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.gramayatri.app.databinding.ActivitySplashBinding
import com.gramayatri.app.ui.main.MainActivity

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.logo.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, com.gramayatri.app.R.anim.fade_in))
        binding.title.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, com.gramayatri.app.R.anim.fade_in))
        binding.subtitle.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, com.gramayatri.app.R.anim.fade_in))

        binding.root.postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2200)
    }
}

