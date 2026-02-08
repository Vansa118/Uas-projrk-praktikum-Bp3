// food_runs/app/src/main/java/com/example/food_runs/ProfileActivity.kt
package com.example.food_runs

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var ivProfilePic: ImageView
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Inisialisasi View dengan ID yang benar sesuai XML
        ivProfilePic = findViewById(R.id.ivProfilePic)
        etName = findViewById(R.id.etProfileName)
        etEmail = findViewById(R.id.etProfileEmail)
        val btnBack = findViewById<ImageView>(R.id.btnBackProfile)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Memuat data yang tersimpan
        loadProfileData()

        // Fungsi Tombol Kembali
        btnBack.setOnClickListener {
            finish()
        }

        // Fungsi Simpan Data
        btnSave.setOnClickListener {
            saveProfileData()
        }

        // Fungsi Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun loadProfileData() {
        val sharedPref = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        etName.setText(sharedPref.getString("NAME", "User Name"))
        etEmail.setText(sharedPref.getString("EMAIL", "user@mail.com"))
    }

    private fun saveProfileData() {
        val sharedPref = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("NAME", etName.text.toString())
            putString("EMAIL", etEmail.text.toString())
            apply()
        }
        Toast.makeText(this, "Profil Diperbarui!", Toast.LENGTH_SHORT).show()
    }
}