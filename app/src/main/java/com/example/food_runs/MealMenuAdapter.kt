package com.example.food_runs

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MealMenuAdapter(private val list: ArrayList<Food>) : RecyclerView.Adapter<MealMenuAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivRowImg)
        val name: TextView = view.findViewById(R.id.tvRowName)
        val desc: TextView = view.findViewById(R.id.tvRowDesc)
        val price: TextView = view.findViewById(R.id.tvRowPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_meal_row, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = list[position]
        holder.name.text = item.name
        holder.desc.text = item.desc
        holder.price.text = item.price
        holder.img.setImageResource(item.image)
    }

    override fun getItemCount() = list.size
}