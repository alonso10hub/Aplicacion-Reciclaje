package com.example.aplicacionreciclaje.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "consejo")
data class Consejo(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_consejo") var idConsejo: Int = 0,
    @ColumnInfo(name = "titulo") var titulo: String,
    @ColumnInfo(name = "descripcion") var descripcion: String,
    @ColumnInfo(name = "categoria") var categoria: String, // Vidrio , papel y así
    @ColumnInfo(name = "impacto") var impacto: String // Solo hay alto, medio o bajo
) : Serializable

