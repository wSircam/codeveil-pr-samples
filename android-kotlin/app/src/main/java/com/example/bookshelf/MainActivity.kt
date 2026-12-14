package com.example.bookshelf

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    private val repository = BookRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val count = findViewById<TextView>(R.id.bookCount)
        count.text = repository.all().size.toString()
    }
}
