package com.example.bookshelf.generated

fun pagesOf(id: Long): Int = GeneratedCatalog.entries.first { it.first == id }.third
