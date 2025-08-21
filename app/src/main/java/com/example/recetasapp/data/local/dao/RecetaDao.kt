package com.example.recetasapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.recetasapp.data.local.entity.RecetaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetaDao {
    @Query("SELECT * FROM recetas")
    fun getAllRecetas(): Flow<List<RecetaEntity>>

    @Query("SELECT * FROM recetas WHERE nombre LIKE :searchQuery")
    fun searchRecetasByName(searchQuery: String): Flow<List<RecetaEntity>>

    @Query("SELECT * FROM recetas WHERE tags LIKE '%' || :tag || '%'")
    fun filterRecetasByTag(tag: String): Flow<List<RecetaEntity>>

    @Query("SELECT * FROM recetas WHERE id = :recetaId")
    fun getRecetaById(recetaId: Long): Flow<RecetaEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(recetas: List<RecetaEntity>)
}