package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: FoodAdapter
    private val foodList = ArrayList<Food>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- 1. SETUP RECYCLERVIEW ---
        val rv = findViewById<RecyclerView>(R.id.rvFood)
        rv.layoutManager = GridLayoutManager(this, 2)

        // Perbaikan: Menggunakan gambar asli dari R.drawable agar gambar muncul
        foodList.add(Food("Chicken Burger", "Tasty", "$ 20.00", 4.5, R.drawable.img_burger1))
        foodList.add(Food("Cheese Burger", "Yummy", "$ 15.00", 4.8, R.drawable.img_burger2))
        foodList.add(Food("Pizza", "Large", "$ 25.00", 4.2, R.drawable.img_pizza))
        foodList.add(Food("Sandwich", "Healthy", "$ 10.00", 4.0, R.drawable.img_burger1))

        adapter = FoodAdapter(foodList)
        rv.adapter = adapter

        // --- 2. FUNGSI SEARCH (PENCARIAN) ---
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterList(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // --- 3. LOGIKA NAVIGASI (Perbaikan Unresolved Reference 'context') ---

        // Header Profile
        findViewById<ImageView>(R.id.ivProfile).setOnClickListener {
            // Cukup gunakan 'this' di dalam Activity
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // See All Menu
        findViewById<TextView>(R.id.tvSeeAll).setOnClickListener {
            startActivity(Intent(this, MealMenuActivity::class.java))
        }

        // Navigasi Bawah
        findViewById<ImageView>(R.id.ivProfileNav).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        findViewById<ImageView>(R.id.ivCartNav).setOnClickListener {
            // Perbaikan: Gunakan 'this', bukan 'intent.context'
            startActivity(Intent(this, OrderDetailActivity::class.java))
        }

        findViewById<ImageView>(R.id.ivChatNav).setOnClickListener {
            startActivity(Intent(this, MessageListActivity::class.java))
        }
    }

    // Fungsi untuk memfungsikan fitur Search
    private fun filterList(query: String) {
        val filteredList = ArrayList<Food>()
        for (item in foodList) {
            if (item.name.lowercase().contains(query.lowercase())) {
                filteredList.add(item)
            }
        }
        adapter.updateList(filteredList)
    }
}