package com.example.bookshelf

data class Book(
    val id: Long,
    val title: String,
    val author: String,
    val pages: Int,
    val isFinished: Boolean = false,
    val rating: Int = -1,
)
