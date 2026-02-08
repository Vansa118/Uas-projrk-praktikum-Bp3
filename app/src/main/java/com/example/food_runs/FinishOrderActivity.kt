package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Toast

class FinishOrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_finish_order)

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnSkip = findViewById<Button>(R.id.btnSkip)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val etFeedback = findViewById<EditText>(R.id.etFeedback)

        // Aksi Tombol Submit
        btnSubmit.setOnClickListener {
            val rating = ratingBar.rating
            val feedback = etFeedback.text.toString()

            Toast.makeText(this, "Feedback Sent! Rating: $rating", Toast.LENGTH_SHORT).show()
            goToHome()
        }

        // Aksi Tombol Skip
        btnSkip.setOnClickListener {
            goToHome()
        }
    }

    private fun goToHome() {
        // Kembali ke Halaman Utama (Home)
        val intent = Intent(this, MainActivity::class.java)
        // Flag ini menghapus semua history halaman sebelumnya (agar tombol Back HP langsung keluar app)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}