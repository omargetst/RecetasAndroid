package com.example.recetasapp.data.repository

import com.example.recetasapp.data.local.dao.RecetaDao
import com.example.recetasapp.data.local.entity.RecetaEntity
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class RecetasRepository @Inject constructor(
    private val recetaDao: RecetaDao
) {
    fun getAllRecetas(): Flow<List<RecetaEntity>> {
        return recetaDao.getAllRecetas()
    }

    fun searchRecetas(query: String): Flow<List<RecetaEntity>> {
        return recetaDao.searchRecetasByName("%$query%")
    }

    fun filterRecetasByTag(tag: String): Flow<List<RecetaEntity>> {
        return recetaDao.filterRecetasByTag(tag)
    }

    fun getRecetaById(id: Long): Flow<RecetaEntity> {
        return recetaDao.getRecetaById(id)
    }
}