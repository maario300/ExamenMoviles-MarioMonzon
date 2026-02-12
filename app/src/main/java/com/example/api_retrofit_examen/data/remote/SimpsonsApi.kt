package com.example.api_retrofit_examen.data.remote

import com.example.api_retrofit_examen.data.model.CharacterDto
import com.example.api_retrofit_examen.data.model.PagedResponse
import retrofit2.http.GET

interface SimpsonsApi {

    @GET("products")
    suspend fun getProducts(): PagedResponse<CharacterDto>
}