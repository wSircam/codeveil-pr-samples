package com.example.bookshelf.remote

import com.example.bookshelf.phone.Call as PhoneCall
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface AuthorApi {
    @GET("authors/{id}")
    fun author(@Path("id") id: Long): Call<String>
}

class AuthorHotline(private val api: AuthorApi) {
    fun callAuthor(id: Long, number: String): Boolean {
        val phone = PhoneCall(number, 60)
        val remote = api.author(id).execute()
        return phone.execute().isSuccessful() && remote.isSuccessful
    }
}
