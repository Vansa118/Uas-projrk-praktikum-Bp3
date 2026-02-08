package com.example.food_runs

data class ChatMessage(
    val text: String,
    val isUser: Boolean // True = User (Kanan), False = Bot (Kiri)
)