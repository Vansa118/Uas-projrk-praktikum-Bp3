package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val ivImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvDesc = findViewById<TextView>(R.id.tvDetailDesc)
        val tvRating = findViewById<TextView>(R.id.tvDetailRating)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnAdd = findViewById<Button>(R.id.btnAddToCart)

        // Ambil Data dari Intent
        val name = intent.getStringExtra("EXTRA_NAME") ?: "No Name"
        val desc = intent.getStringExtra("EXTRA_DESC") ?: "No Description"
        val price = intent.getStringExtra("EXTRA_PRICE") ?: "$ 0.00"
        val rating = intent.getDoubleExtra("EXTRA_RATING", 0.0)
        val imageRes = intent.getIntExtra("EXTRA_IMAGE", 0)

        // Pasang ke View
        tvName.text = name
        tvDesc.text = desc
        tvRating.text = "$rating Rating"

        // PERBAIKAN: Menampilkan gambar yang dikirim
        if (imageRes != 0) {
            ivImage.setImageResource(imageRes)
        }

        btnAdd.text = "Add To Cart - $price"

        btnBack.setOnClickListener { finish() }

        btnAdd.setOnClickListener {
            val foodToAdd = Food(name, desc, price, rating, imageRes)
            CartDB.items.add(CartItem(foodToAdd, 1))
            Toast.makeText(this, "$name added to cart!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, OrderDetailActivity::class.java))
        }
    }
}