package com.alixmontesinos.aicatsapp.viewmodel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.alixmontesinos.aicatsapp.data.local.AppDatabase
import com.alixmontesinos.aicatsapp.data.local.FavoriteCatEntity
import com.alixmontesinos.aicatsapp.data.model.CatDetails
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).favoriteCatDao()

    fun getFavorites(): Flow<List<FavoriteCatEntity>> = dao.getAllFavorites()

    fun isFavorite(id: String): Flow<Boolean> = dao.isFavorite(id)

    fun addFavorite(details: CatDetails, name: String) {
        val entity = FavoriteCatEntity(
            id = details.id,
            name = name,
            imageUrl = details.imageUrl,
            theme = details.theme,
            description = details.description
        )

        viewModelScope.launch {
            dao.insert(entity)
        }
    }

    fun removeFavorite(id: String) {
        viewModelScope.launch {
            dao.deleteById(id)
        }
    }
}
