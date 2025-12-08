package com.alixmontesinos.aicatsapp.data.repository

import com.alixmontesinos.aicatsapp.data.api.RetrofitInstance
import com.alixmontesinos.aicatsapp.data.model.Cat
import com.alixmontesinos.aicatsapp.data.model.CatDetails

class CatRepository {

    suspend fun searchCats(query: String): List<Cat> {
        val result = RetrofitInstance.api.searchCats(query = query)

        return result.mapIndexed { index, dto ->
            Cat(
                id = dto.id,
                name = "Cat ${index + 1}",
                imageUrl = dto.imageUrl
            )
        }
    }

    // 👇 NUEVO
    suspend fun getCatDetails(id: String): CatDetails {
        val info = RetrofitInstance.api.getCatInfo(id)

        return CatDetails(
            id = info.id,
            imageUrl = info.url,
            theme = info.theme,
            description = info.prompt   // usamos el prompt como "description"
        )
    }
}
