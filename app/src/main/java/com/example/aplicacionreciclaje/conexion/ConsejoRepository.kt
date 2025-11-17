package com.example.aplicacionreciclaje.conexion

import androidx.lifecycle.LiveData
import com.example.aplicacionreciclaje.model.Consejo

class ConsejoRepository(private val consejoDAO: ConsejoDAO) {
    val allConsejos: LiveData<List<Consejo>> = consejoDAO.getAll()

    fun getConsejoById(id: Int): LiveData<Consejo> = consejoDAO.getConsejoById(id)

    suspend fun insert(consejo: Consejo) {
        consejoDAO.insert(consejo)
    }

    suspend fun insertAll(consejos: List<Consejo>) {
        consejoDAO.insertAll(consejos)
    }

    suspend fun update(consejo: Consejo){
        consejoDAO.update(consejo)
    }
    suspend fun delete(consejo: Consejo){
        consejoDAO.delete(consejo)
    }
}
