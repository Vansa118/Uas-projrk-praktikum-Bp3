package com.example.food_runs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class OrderDetailActivity : AppCompatActivity() {

    private lateinit var tvSubTotal: TextView
    private lateinit var tvTotal: TextView
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)

        tvSubTotal = findViewById(R.id.tvSubTotal)
        tvTotal = findViewById(R.id.tvTotal)
        val rv = findViewById<RecyclerView>(R.id.rvCart)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)

        // Setup List
        rv.layoutManager = LinearLayoutManager(this)

        // Pasang Adapter
        adapter = CartAdapter {
            calculateTotal() // Callback: Hitung ulang setiap kali tombol +/- ditekan
        }
        rv.adapter = adapter

        // Hitung total awal saat halaman dibuka
        calculateTotal()

        // Tombol Place Order
        btnPlaceOrder.setOnClickListener {
            if (CartDB.items.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                // Kosongkan Keranjang
                CartDB.items.clear()

                // Pindah ke Finish Order
                val intent = Intent(this, FinishOrderActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun calculateTotal() {
        val subTotal = CartDB.getTotalPrice()
        val deliveryFee = 10.0 // Biaya ongkir misal $10
        val total = subTotal + deliveryFee

        tvSubTotal.text = "$ $subTotal"
        tvTotal.text = "$ $total"
    }
}