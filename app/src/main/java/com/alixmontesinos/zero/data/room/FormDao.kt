package com.alixmontesinos.zero.data.room


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow


@Dao
interface FormDao {

    @Query("SELECT * FROM form_entries WHERE isDraft = 1 LIMIT 1")
    fun getDraft(): Flow<FormEntity?>

    @Upsert
    suspend fun upsert(entity: FormEntity)


    @Query("DELETE FROM form_entries WHERE isDraft = 1")
    suspend fun clearDraft()


    @Query("SELECT * FROM form_entries WHERE isDraft = 0 ORDER BY id DESC")
    fun getSavedEntries(): Flow<List<FormEntity>>
}
