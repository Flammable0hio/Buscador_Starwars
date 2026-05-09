package com.example.starwarsbuscador.data.network

import com.example.starwarsbuscador.data.model.PeopleResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("people/")
    suspend fun getCharacters(@Query("page") page: Int = 1): PeopleResponse
}