package com.example.bookshelf

class BookRepository {
    private val books = mutableListOf<Book>()

    fun all(): List<Book> = books.toList()

    fun add(book: Book) {
        books.add(book)
    }

    fun finished(): List<Book> = books.filter { it.isFinished }

    fun byAuthor(author: String): List<Book> =
        books.filter { it.author.equals(author, ignoreCase = true) }
}
