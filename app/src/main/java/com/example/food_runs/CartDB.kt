package com.example.food_runs

data class CartItem(
    val food: Food,
    var quantity: Int
)

object CartDB {
    val items = ArrayList<CartItem>()

    // Fungsi untuk menambah item tanpa duplikat
    fun addItem(food: Food) {
        val existingItem = items.find { it.food.name == food.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            items.add(CartItem(food, 1))
        }
    }

    fun getTotalPrice(): Double {
        var total = 0.0
        for (item in items) {
            val cleanPrice = item.food.price.replace("$", "").trim()
            val priceValue = cleanPrice.toDoubleOrNull() ?: 0.0
            total += (priceValue * item.quantity)
        }
        return total
    }
}