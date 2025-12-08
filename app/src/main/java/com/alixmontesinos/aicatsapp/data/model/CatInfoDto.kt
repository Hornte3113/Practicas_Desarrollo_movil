package com.alixmontesinos.aicatsapp.data.model



data class CatInfoDto(
    val url: String,
    val id: String,
    val prompt: String,
    val dateCreated: Long,
    val theme: String
)
