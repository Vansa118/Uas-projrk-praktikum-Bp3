package com.example.food_runs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MealMenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal_menu)

        val btnBack = findViewById<ImageView>(R.id.btnBackMenu)
        val rv = findViewById<RecyclerView>(R.id.rvMealMenu)

        // Setup RecyclerView (List Vertikal)
        rv.layoutManager = LinearLayoutManager(this)

        // Buat Data Dummy sesuai Gambar
        val menuList = ArrayList<Food>()
        // Gunakan gambar default dulu (R.mipmap.ic_launcher)
        menuList.add(Food("Chicken Spagetti", "1 Big Pack", "$ 7", 4.5, R.mipmap.ic_launcher))
        menuList.add(Food("Jollof Rice", "1 Combo pack", "$ 10", 4.2, R.mipmap.ic_launcher))
        menuList.add(Food("Fruity Pancakes", "Noodle Home", "$ 12", 4.8, R.mipmap.ic_launcher))
        menuList.add(Food("Pepper Pizza", "5kg box of Pizza", "$ 15", 4.0, R.mipmap.ic_launcher))

        // Pasang Adapter
        rv.adapter = MealMenuAdapter(menuList)

        // Tombol Back
        btnBack.setOnClickListener {
            finish()
        }
    }
}