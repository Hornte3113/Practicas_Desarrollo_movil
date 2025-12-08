package com.alixmontesinos.aicatsapp.data.api

import com.alixmontesinos.aicatsapp.data.model.CatApiDto
import com.alixmontesinos.aicatsapp.data.model.CatInfoDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AiCatsApi {

    @GET("cat/search")
    suspend fun searchCats(
        @Query("query") query: String,
        @Query("limit") limit: Int = 20,
        @Query("size") size: Int = 512,
        @Query("theme") theme: String = "All",
        @Query("descending") descending: Boolean = false
    ): List<CatApiDto>


    @GET("cat/info/{id}")
    suspend fun getCatInfo(
        @Path("id") id: String
    ): CatInfoDto
}

