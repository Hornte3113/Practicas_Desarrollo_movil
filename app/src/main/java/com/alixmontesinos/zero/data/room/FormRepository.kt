package com.alixmontesinos.zero.data.room // O tu ruta

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FormRepository @Inject constructor(private val dao: FormDao) {


    fun getEntries(): Flow<List<FormEntity>> = dao.getSavedEntries()


    fun getDraft(): Flow<FormEntity?> = dao.getDraft()


    suspend fun updateDraft(nombre: String, email: String, telefono: String) {

        val currentDraft = getDraft().firstOrNull()
        val draftEntity = FormEntity(
            id = currentDraft?.id ?: 0,
            nombre = nombre,
            email = email,
            telefono = telefono,
            isDraft = true
        )
        dao.upsert(draftEntity)
    }


    suspend fun saveDraftAsEntry() {
        val currentDraft = getDraft().firstOrNull()
        if (currentDraft != null) {

            val finalEntry = currentDraft.copy(isDraft = false)
            dao.upsert(finalEntry)
        }
    }
}
