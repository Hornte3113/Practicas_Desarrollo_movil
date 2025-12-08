package com.alixmontesinos.aicatsapp.data.local



import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_cats")
data class FavoriteCatEntity(
    @PrimaryKey val id: String,
    val name: String,
    val imageUrl: String,
    val theme: String,
    val description: String
)
