package com.aya.post7

import retrofit2.Call
import retrofit2.http.GET

interface BookApiService {
    @GET("en/books")
    fun getBooks(): Call<List<Book>>
}
