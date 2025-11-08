package com.example.firstappliaction

import androidx.annotation.DrawableRes
import java.io.Serializable

data class ShopItem(
    @DrawableRes
    val imageResId: Int,
    val name: String,
    val price: String,
    val description: String
) : Serializable


