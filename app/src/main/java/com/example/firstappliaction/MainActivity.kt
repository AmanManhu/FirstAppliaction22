package com.example.firstappliaction

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recycleview = findViewById<RecyclerView>(R.id.RecycleView)
        val itemList = listOf(
            ShopItem(R.drawable.image1, "Котлеты", "250 сом","свежие котлеты сочные горячие заказывай сейчас"),
            ShopItem(R.drawable.image2, "Торт", "1300 сом", "идеальный тор для день рождения суперская"),
            ShopItem(R.drawable.image3, "Торт Сливочный", "200 сом", "Описание для товара 3"),
            ShopItem(R.drawable.image4, "Лимон", "100 сом", "Описание для товара 4"),
            ShopItem(R.drawable.image5, "Фрукт", "200 сом", "Описание для товара 5"),
            ShopItem(R.drawable.image6, "Ролы(6шт)", "300 сом", "Описание для товара 6"),
            ShopItem(R.drawable.image7, "Крылышки", "389 сом", "Описание для товара 7"),
            ShopItem(R.drawable.image8, "Виноград", "400 сом", "Описание для товара 8"),
            ShopItem(R.drawable.image9, "Орех(1кг)", "550 сом", "Описание для товара 9"),
            ShopItem(R.drawable.image10, "Кола(0.5)", "70 сом", "Описание для товара 10"),
            ShopItem(R.drawable.image11, "Какос", "600 сом", "Описание для товара 11"),
            ShopItem(R.drawable.image12, "Фрукт(1кг)", "300 сом", "Описание для товара 12"),
            ShopItem(R.drawable.image13, "Суп", "190 сом", "Описание для товара 13"),
            ShopItem(R.drawable.image14, "Суп с мясом", "300 сом", "Описание для товара 14"),
            ShopItem(R.drawable.image15, "Гамбургер", "340 сом", "Описание для товара 15"),
            ShopItem(R.drawable.image16, "Манго", "400 сом", "Описание для товара 16"),
            ShopItem(R.drawable.image17, "Чипсы", "80 сом", "Описание для товара 17"),
            ShopItem(R.drawable.image18, "Котлеты", "200 сом", "Описание для товара 18"),
            ShopItem(R.drawable.image19, "Булочка", "40 сом", "Описание для товара 19"),
            ShopItem(R.drawable.image20, "Хурма", "50 сом", "Описание для товара 20"),
            ShopItem(R.drawable.image21, "Лагман", "250 сом", "Описание для товара 21"),
            ShopItem(R.drawable.image22, "Торт кекс", "340 сом", "Описание для товара 22"),
            ShopItem(R.drawable.image23, "Свежа...", "330 сом", "Описание для товара 23"),
            ShopItem(R.drawable.image24, "Шаурма", "200 сом", "Описание для товара 24")
        )

        val adapter = ShopAdapter(itemList) { clickedItem ->
            val detailFragment = DetailFragment()
            val information = Bundle()
            information.putSerializable("key1", clickedItem)
            detailFragment.arguments = information
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null).commit()
        }
        recycleview.adapter = adapter
    }
}
