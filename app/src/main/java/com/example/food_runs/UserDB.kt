package com.example.food_runs

data class User(
    val name: String,
    val email: String,
    val pass: String
)

object UserDB {
    // Kita isi langsung dengan 1 user default
    val users = arrayListOf(
        User("Admin", "admin@gmail.com", "123456")

    )
}