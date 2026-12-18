package com.example.bookshelf

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast as ShortToast
import com.example.bookshelf.BookRepository as ShelfStore

class MainActivity : Activity() {
    private val repository = ShelfStore()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LOCKED
        setContentView(R.layout.activity_main)
        val count = findViewById<TextView>(R.id.bookCount)
        val books = repository.all()
        count.text = books.size.toString()
        android.util.Log.d("Bookshelf", "Loaded ${books.size} books")
        if (books.size > 250) {
            ShortToast.makeText(this, "Your shelf is full", ShortToast.LENGTH_LONG).show()
        }
        window.setFlags(
            android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
            android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
        )
    }

    override fun onResume() {
        super.onResume()
        val books = repository.all()
        findViewById<TextView>(R.id.bookCount).text = books.size.toString()
    }
}
