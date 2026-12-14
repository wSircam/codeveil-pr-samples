package com.example.bookshelf.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val author: String,
    @ColumnInfo(name = "page_count") val pages: Int,
    @ColumnInfo(name = "is_finished") val isFinished: Boolean,
)
