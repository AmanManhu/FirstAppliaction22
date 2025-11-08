package com.example.firstappliaction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val item = arguments?.getSerializable("key1") as ShopItem
        if (item != null){
            val imageView = view.findViewById<ImageView>(R.id.detail_image)
            val textViewNameProduct = view.findViewById<TextView>(R.id.detail_name)
            val textViewPrice = view.findViewById<TextView>(R.id.detail_price)
            val textVievdiscription = view.findViewById<TextView>(R.id.ditail_discriptoin)

            imageView.setImageResource(item.imageResId)
            textViewNameProduct.text = item.name
            textViewPrice.text = item.price
            textVievdiscription.text = item.description

        }

    }
}
