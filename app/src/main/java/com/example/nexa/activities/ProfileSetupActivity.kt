// ProfileSetupActivity.kt
package com.example.nexa.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.nexa.R
import com.example.nexa.profile.ProfileManager

class ProfileSetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_setup)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val statusInput = findViewById<EditText>(R.id.statusInput)
        val avatarGroup = findViewById<RadioGroup>(R.id.avatarGroup)
        val saveButton = findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val status = statusInput.text.toString().trim()
            val avatarId = avatarGroup.checkedRadioButtonId
            val avatar = when (avatarId) {
                R.id.avatarA -> "A"
                R.id.avatarB -> "B"
                R.id.avatarC -> "C"
                else -> "?"
            }

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            ProfileManager.saveProfile(this, name, avatar, status)
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}
