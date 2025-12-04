package com.example.laba4.data.repository

import com.example.laba4.data.api.ApiClient
import com.example.laba4.data.database.UniversityDao
import com.example.laba4.data.model.University
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class UniversityRepository(
    private val universityDao: UniversityDao
) {
    private val apiService = ApiClient.universitiesApiService

    fun getAllUniversitiesFlow(): Flow<List<University>> {
        return universityDao.getAllUniversities()
    }

    suspend fun refreshUniversities() {
        try {
            val remoteUniversities = apiService.getUniversities()
            
            // Отримуємо поточні дані з БД
            val cachedUniversities = universityDao.getAllUniversities().first()
            
            // Перевіряємо, чи дані змінилися (порівнюємо розміри та назви)
            val hasChanges = cachedUniversities.size != remoteUniversities.size ||
                    cachedUniversities.map { it.name }.sorted() != remoteUniversities.map { it.name }.sorted() ||
                    cachedUniversities.isEmpty()
            
            // Якщо дані змінилися або БД порожня, оновлюємо
            if (hasChanges && remoteUniversities.isNotEmpty()) {
                universityDao.deleteAll()
                universityDao.insertAll(remoteUniversities)
            }
        } catch (e: Exception) {
            // Якщо мережа недоступна, залишаємо дані з БД
            e.printStackTrace()
            throw e // Прокидаємо помилку далі для обробки в ViewModel
        }
    }

    suspend fun getUniversityByName(name: String): University? {
        return universityDao.getUniversityByName(name)
    }
}

