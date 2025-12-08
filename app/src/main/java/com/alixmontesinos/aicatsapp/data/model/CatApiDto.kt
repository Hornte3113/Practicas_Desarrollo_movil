package com.alixmontesinos.aicatsapp.data.model



import com.google.gson.annotations.SerializedName

data class CatApiDto(
    val id: String,
    @SerializedName("url") val imageUrl: String
)
