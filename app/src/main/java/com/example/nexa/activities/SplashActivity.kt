// SplashActivity.kt
package com.example.nexa.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.nexa.R
import com.example.nexa.profile.ProfileManager

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_Nexa)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            val next = if (ProfileManager.isProfileSetup(this)) {
                Intent(this, HomeActivity::class.java)
            } else {
                Intent(this, ProfileSetupActivity::class.java)
            }
            startActivity(next)
            finish()
        }, 2000)
    }
}
