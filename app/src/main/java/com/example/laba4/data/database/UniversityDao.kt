package com.example.laba4.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.laba4.data.model.University
import kotlinx.coroutines.flow.Flow

@Dao
interface UniversityDao {
    @Query("SELECT * FROM universities ORDER BY name ASC")
    fun getAllUniversities(): Flow<List<University>>

    @Query("SELECT * FROM universities WHERE name = :name LIMIT 1")
    suspend fun getUniversityByName(name: String): University?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(universities: List<University>)

    @Query("DELETE FROM universities")
    suspend fun deleteAll()
}

