package com.example.buscadordelibros.network

import com.example.buscadordelibros.data.BookSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleBooksApiService {
    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("key") apiKey: String = "Aqui va tu api key",
        @Query("maxResults") maxResults: Int = 40
    ): BookSearchResponse
}

object GoogleBooksApi {
    private const val BASE_URL = "https://www.googleapis.com/books/v1/"
    
    fun create(): GoogleBooksApiService {
        return retrofit2.Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(GoogleBooksApiService::class.java)
    }
}
