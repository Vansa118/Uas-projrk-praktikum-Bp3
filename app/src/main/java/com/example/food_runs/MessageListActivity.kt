package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.cardview.widget.CardView

class MessageListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_message_list)

        // Klik Driver
        findViewById<CardView>(R.id.cardDriver).setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("EXTRA_NAME", "Driver - Segun")
            startActivity(intent)
        }

        // Klik Resto
        findViewById<CardView>(R.id.cardResto).setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("EXTRA_NAME", "Burger King")
            startActivity(intent)
        }
    }
}
