package com.example.api_retrofit_examen.data.repository

import com.example.api_retrofit_examen.data.model.CharacterDto
import com.example.api_retrofit_examen.data.remote.SimpsonsApi

class SimpsonsRepository(
    private val api: SimpsonsApi
) {
    suspend fun getProducts(): List<CharacterDto> =
        api.getProducts().results
}