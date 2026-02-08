package com.example.food_runs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    private lateinit var adapter: ChatAdapter
    private lateinit var chatList: ArrayList<ChatMessage>
    private lateinit var rvChat: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        // 1. Inisialisasi View
        val btnBack = findViewById<ImageView>(R.id.btnBackChat)
        val btnSend = findViewById<ImageView>(R.id.btnSend)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val rvChat = findViewById<RecyclerView>(R.id.rvChat)

        // Cari TextView Judul (Pastikan ID ini ada di XML kamu)
        val tvTitle = findViewById<TextView>(R.id.tvChatTitle)

        // 2. Ambil Nama dari Halaman Sebelumnya (Intent)
        // Jika tidak ada data kiriman, defaultnya pakai kata "Chat"
        val chatName = intent.getStringExtra("EXTRA_NAME") ?: "Chat"

        // 3. Ubah Judul di Header sesuai Nama Orang
        tvTitle.text = chatName

        // 4. Setup RecyclerView (Daftar Chat)
        chatList = ArrayList()

        // Pesan Basa-basi Awal (Otomatis)
        chatList.add(ChatMessage("Hello! This is $chatName.", false))
        chatList.add(ChatMessage("How can I help you with your order?", false))

        adapter = ChatAdapter(chatList)
        rvChat.layoutManager = LinearLayoutManager(this)
        rvChat.adapter = adapter

        // 5. Logic Tombol Kirim Pesan
        btnSend.setOnClickListener {
            val messageText = etMessage.text.toString().trim()

            if (messageText.isNotEmpty()) {
                // A. Tampilkan pesan User (Kanan, Merah)
                addMessage(messageText, true)
                etMessage.text.clear() // Kosongkan kolom input

                // B. Simulasi Bot Membalas (Delay 1 detik)
                Handler(Looper.getMainLooper()).postDelayed({
                    val botReply = "Okay, I understand. Let me check that for you."
                    // Tampilkan pesan Bot (Kiri, Putih)
                    addMessage(botReply, false)
                }, 1000)
            }
        }

        // 6. Tombol Back
        btnBack.setOnClickListener {
            finish() // Kembali ke daftar pesan
        }
    }

    // Fungsi Helper: Menambahkan pesan ke list & scroll ke bawah otomatis
    private fun addMessage(text: String, isUser: Boolean) {
        chatList.add(ChatMessage(text, isUser))
        adapter.notifyItemInserted(chatList.size - 1)

        // Auto scroll ke pesan paling baru
        val rvChat = findViewById<RecyclerView>(R.id.rvChat)
        rvChat.scrollToPosition(chatList.size - 1)
    }
}