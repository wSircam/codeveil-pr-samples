package com.example.bookshelf.network

import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApi {
    @GET("books")
    suspend fun search(@Query("q") query: String, @Query("page") page: Int): List<BookDto>

    @GET("books/{id}")
    fun byId(@Path("id") id: Long): Call<BookDto>

    @POST("books")
    suspend fun create(
        @Header("X-Api-Key") apiKey: String,
        @Body book: BookDto,
    ): Response<BookDto>
}
