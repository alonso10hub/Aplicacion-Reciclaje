package com.example.aplicacionreciclaje.conexion

import androidx.lifecycle.LiveData
import com.example.aplicacionreciclaje.model.Reciclaje

class ReciclajeRepository(private val reciclajeDAO: ReciclajeDAO) {

    val allReciclajes: LiveData<List<Reciclaje>> = reciclajeDAO.getAllReciclajes()

    val reciclajesCount: LiveData<Int> = reciclajeDAO.getReciclajesCount()
    val totalPuntos: LiveData<Int> = reciclajeDAO.getTotalPuntos()
    // -----------------------------------------------------

    suspend fun insert(reciclaje: Reciclaje) {
        reciclajeDAO.insert(reciclaje)
    }
}
