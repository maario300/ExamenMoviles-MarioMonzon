package com.example.api_retrofit_examen.data.model

import android.media.Image
import com.squareup.moshi.Json

data class CharacterDto(
    @Json(name = "_id") val id: String,
    val name: String,
    val description: String? = null,
    val price: Double,
    val category: String,
    val image: String,
    val active: Boolean
)