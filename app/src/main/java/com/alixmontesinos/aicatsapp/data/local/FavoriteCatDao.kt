package com.alixmontesinos.aicatsapp.data.local


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteCatDao {

    @Query("SELECT * FROM favorite_cats")
    fun getAllFavorites(): Flow<List<FavoriteCatEntity>>

    @Query("SELECT COUNT(*) > 0 FROM favorite_cats WHERE id = :id")
    fun isFavorite(id: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cat: FavoriteCatEntity)

    @Query("DELETE FROM favorite_cats WHERE id = :id")
    suspend fun deleteById(id: String)
}
