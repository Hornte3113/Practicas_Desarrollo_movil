package com.alixmontesinos.aicatsapp.data.repository



import com.alixmontesinos.aicatsapp.data.api.RetrofitInstance
import com.alixmontesinos.aicatsapp.data.model.Cat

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
}
