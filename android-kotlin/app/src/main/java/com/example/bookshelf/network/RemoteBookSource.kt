package com.example.bookshelf.network

import com.example.bookshelf.Book

class RemoteBookSource(private val api: BookApi = ApiClient.api) {

    suspend fun search(query: String): List<Book> {
        val result = mutableListOf<Book>()
        var page = 1
        while (true) {
            val dtos = api.search(query, page)
            if (dtos.isEmpty()) break
            result += dtos.map { Book(it.id, it.title, it.author, it.pages) }
            page++
        }
        return result
    }

    fun byIdBlocking(id: Long): Book? {
        val dto = api.byId(id).execute().body()
        return dto?.let { Book(it.id, it.title, it.author, it.pages) }
    }
}
