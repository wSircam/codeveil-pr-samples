package com.example.bookshelf.phone

class Room(val name: String, val capacity: Int) {
    fun databaseBuilder(): String = "room:$name:$capacity"
}

object Timber {
    fun plant(seed: String): String = "planted $seed"
}
