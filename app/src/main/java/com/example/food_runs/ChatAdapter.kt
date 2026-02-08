package com.example.food_runs

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val messageList: ArrayList<ChatMessage>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // Kode unik untuk membedakan tipe pesan
    private val TYPE_LEFT = 1
    private val TYPE_RIGHT = 2

    // Kelas Penampung Pesan (Sama untuk kiri & kanan, cuma beda layout)
    class ChatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMsg: TextView = itemView.findViewById(R.id.tvMessage)
    }

    // Menentukan layout mana yang dipakai berdasarkan 'isUser'
    override fun getItemViewType(position: Int): Int {
        return if (messageList[position].isUser) TYPE_RIGHT else TYPE_LEFT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_RIGHT) {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_right, parent, false)
            ChatViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_left, parent, false)
            ChatViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messageList[position]
        // Karena ViewHolder-nya sama, kita casting saja
        val chatHolder = holder as ChatViewHolder
        chatHolder.tvMsg.text = message.text
    }

    override fun getItemCount() = messageList.size
}