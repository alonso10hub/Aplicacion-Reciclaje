package com.example.aplicacionreciclaje.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "reciclaje")
data class Reciclaje(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var tipo: String,
    var cantidad: String, // en kilos
    var fecha: Long
) : Serializable
