package com.example.food_runs

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val onQuantityChanged: () -> Unit // Callback update harga
) : RecyclerView.Adapter<CartAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivThumb)
        val name: TextView = view.findViewById(R.id.tvCartName)
        val price: TextView = view.findViewById(R.id.tvCartPrice)
        val qty: TextView = view.findViewById(R.id.tvQty)
        val btnPlus: ImageView = view.findViewById(R.id.btnPlus)
        val btnMin: ImageView = view.findViewById(R.id.btnMin)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        // Pastikan nama layout XML-nya 'item_cart'
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = CartDB.items[position]

        holder.name.text = item.food.name
        holder.price.text = item.food.price
        holder.qty.text = item.quantity.toString()
        holder.img.setImageResource(item.food.image)

        // Tombol Tambah
        holder.btnPlus.setOnClickListener {
            item.quantity++
            notifyItemChanged(position) // Update tampilan angka
            onQuantityChanged() // Hitung ulang total di Activity
        }

        // Tombol Kurang
        holder.btnMin.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                notifyItemChanged(position)
                onQuantityChanged()
            } else {
                // Opsi: Hapus item jika qty jadi 0 (Opsional)
                // CartDB.items.removeAt(position)
                // notifyDataSetChanged()
                // onQuantityChanged()
            }
        }
    }

    override fun getItemCount() = CartDB.items.size
}