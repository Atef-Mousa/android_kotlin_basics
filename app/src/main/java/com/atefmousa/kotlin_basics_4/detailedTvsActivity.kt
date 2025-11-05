package com.atefmousa.kotlin_basics_4

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class detailedTvsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_tvs)
        val tvs_array = arrayOf(
            tvsClass("lg",1000.0,R.drawable.tv),
            tvsClass("lg",1000.0,R.drawable.tv),
            tvsClass("lg",1000.0,R.drawable.tv),
            tvsClass("hp",1000.0,R.drawable.tv),
            tvsClass("soney",1000.0,R.drawable.tv),
            )

        val adapter = tvsAdapter(tvs_array)
        val recycler_view : RecyclerView = findViewById(R.id.recycler_vew)
        recycler_view.setLayoutManager(androidx.recyclerview.widget.LinearLayoutManager(this))
        recycler_view.adapter = adapter

    }
}