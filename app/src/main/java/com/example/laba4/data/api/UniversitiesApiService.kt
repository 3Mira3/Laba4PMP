package com.example.laba4.data.api

import com.example.laba4.data.model.University
import retrofit2.http.GET
import retrofit2.http.Query

interface UniversitiesApiService {
    @GET("search")
    suspend fun getUniversities(
        @Query("country") country: String = "Ukraine"
    ): List<University>
}

