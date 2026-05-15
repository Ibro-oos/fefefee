package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.RecyclerView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main)

        val recyclerView: RecyclerView = findViewById(R.id.newslist)

        val list = mutableListOf<News>()
        for (i in 1..30) {
            list.add(
                News(
                    title = "Новость № $i",
                    description = "Здесь находится очень важное описание новости номер $i, которое занимает несколько строк.",
                    imageRes = R.mipmap.ic_launcher
                )
            )
        }

        recyclerView.adapter = NewsAdapter(list)
    }
}