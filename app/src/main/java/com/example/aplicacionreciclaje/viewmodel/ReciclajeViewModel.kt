package com.example.aplicacionreciclaje.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.aplicacionreciclaje.conexion.AppDatabase
import com.example.aplicacionreciclaje.conexion.ReciclajeRepository
import com.example.aplicacionreciclaje.model.Reciclaje
import kotlinx.coroutines.launch

class ReciclajeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReciclajeRepository


    val allReciclajes: LiveData<List<Reciclaje>>

    // Esto es para los contadores
    val reciclajesCount: LiveData<Int>
    val totalPuntos: LiveData<Int>


    init {
        val reciclajeDao = AppDatabase.getDatabase(application).reciclajeDAO()
        repository = ReciclajeRepository(reciclajeDao)
        allReciclajes = repository.allReciclajes


        reciclajesCount = repository.reciclajesCount
        totalPuntos = repository.totalPuntos

    }

    fun insert(reciclaje: Reciclaje) = viewModelScope.launch {
        repository.insert(reciclaje)
    }
}
