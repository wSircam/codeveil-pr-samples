package com.example.bookshelf.phone

class Call(val number: String, val durationSeconds: Int) {
    fun execute(): Response = Response(code = if (number.isBlank()) 400 else 200)
    fun enqueue(callback: (Response) -> Unit) = callback(execute())
}

data class Response(val code: Int) {
    fun isSuccessful(): Boolean = code in 200..299
}
