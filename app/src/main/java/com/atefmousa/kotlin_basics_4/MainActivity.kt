package com.atefmousa.kotlin_basics_4

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var cat =arrayOf("Tvs","Phones")

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, cat)

        val list_view : ListView = findViewById(R.id.list_view)
        list_view.adapter = adapter

        list_view.setOnItemClickListener { parent, view, position, id ->
            if (position == 0) {
                val intent = Intent(this, detailedTvsActivity::class.java)
                startActivity(intent)

            } else {
                Toast.makeText(this, "Phones Clicked", Toast.LENGTH_SHORT).show()
            }
        }





    }
}