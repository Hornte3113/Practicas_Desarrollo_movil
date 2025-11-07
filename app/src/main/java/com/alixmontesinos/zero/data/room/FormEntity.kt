package com.alixmontesinos.zero.data.room


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "form_entries")
data class FormEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nombre: String,
    val email: String,
    val telefono: String,
    val isDraft: Boolean = false
)
