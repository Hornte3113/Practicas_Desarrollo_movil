package com.alixmontesinos.zero.data.room


import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FormEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun formDao(): FormDao
}

