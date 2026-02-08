package com.example.food_runs

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class FoodAdapter(private var list: ArrayList<Food>) : RecyclerView.Adapter<FoodAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivFoodImg)
        val name: TextView = view.findViewById(R.id.tvFoodName)
        val price: TextView = view.findViewById(R.id.tvFoodPrice)
        val btnAdd: ImageView = view.findViewById(R.id.ivAddBtn) // Tombol tambah
    }

    fun updateList(newList: ArrayList<Food>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = list[position]
        holder.name.text = item.name
        holder.price.text = item.price
        holder.img.setImageResource(item.image)

        // Klik Gambar -> Ke Detail
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("EXTRA_NAME", item.name)
            intent.putExtra("EXTRA_IMAGE", item.image)
            holder.itemView.context.startActivity(intent)
        }

        // Klik Tombol Tambah -> Masuk Keranjang
        holder.btnAdd.setOnClickListener {
            CartDB.addItem(item)
            Toast.makeText(holder.itemView.context, "${item.name} added!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount() = list.size
}