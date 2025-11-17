package com.example.aplicacionreciclaje.conexion

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.aplicacionreciclaje.model.Reciclaje

@Dao
interface ReciclajeDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(reciclaje: Reciclaje)

    @Query("SELECT * FROM reciclaje ORDER BY fecha DESC")
    fun getAllReciclajes(): LiveData<List<Reciclaje>>

  // Esto es para contrar todos los registros de reciclaje
    @Query("SELECT COUNT(id) FROM reciclaje")
    fun getReciclajesCount(): LiveData<Int>

    // Esto es una funcion para contar los puntos
    @Query("SELECT SUM(cantidad) FROM reciclaje")
    fun getTotalPuntos(): LiveData<Int>
}
