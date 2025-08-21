package com.example.recetasapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.recetasapp.data.local.database.DatabaseConverter


@Entity(tableName = "recetas")
@TypeConverters(DatabaseConverter::class)
data class RecetaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val descripcion: String,
    val tags: List<String>,
    val porciones: Int,
    val carbs: Double,
    val protein: Double,
    val grasa: Double,
    val ingredientes: List<String>,
    val preparacion: List<String>,
    val imagen: String // Nombre de la imagen en res/drawable
)