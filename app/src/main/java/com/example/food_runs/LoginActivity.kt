package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // Tombol Login
        btnLogin.setOnClickListener {
            val inputEmail = etEmail.text.toString()
            val inputPass = etPass.text.toString()

            if (inputEmail.isEmpty() || inputPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                // Cek apakah user ada di UserDB
                var found = false

                for (u in UserDB.users) {
                    // PERBAIKAN DI SINI: gunakan u.pass (bukan u.password)
                    if (u.email == inputEmail && u.pass == inputPass) {
                        found = true
                        break
                    }
                }

                if (found) {
                    Toast.makeText(this, "Login Success!", Toast.LENGTH_SHORT).show()
                    // Pindah ke Home
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Wrong Email or Password", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Link ke Register
        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}