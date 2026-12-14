package com.example.bookshelf.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookDto(
    @SerialName("book_id") val id: Long,
    val title: String,
    val author: String,
    @SerialName("page_count") val pages: Int,
)
