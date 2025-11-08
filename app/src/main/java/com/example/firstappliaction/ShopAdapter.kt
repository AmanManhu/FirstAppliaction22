package com.example.firstappliaction

import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ShopAdapter(
    private val itemList: List<ShopItem>,private val listener:(ShopItem) -> Unit
    ) : RecyclerView.Adapter<ShopAdapter.ShopViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopViewHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shop, parent, false)
        return ShopViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShopViewHolder, position: Int) {
        val currentItem = itemList[position]
        holder.imageView.setImageResource(currentItem.imageResId)
        holder.PricetextView2.text = currentItem.price
        holder.NameProducttextView.text = currentItem.name
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    inner class ShopViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: android.widget.ImageView = itemView.findViewById(R.id.imageView)
        val NameProducttextView: android.widget.TextView =
            itemView.findViewById(R.id.tv_nameProduct)
        val PricetextView2: android.widget.TextView = itemView.findViewById(R.id.tv_price)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val clickedItem = itemList[position]
                    listener(clickedItem)
                }
            }
        }

    }
}

