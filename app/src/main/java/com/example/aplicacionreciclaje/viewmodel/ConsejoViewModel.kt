package com.example.aplicacionreciclaje.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.aplicacionreciclaje.conexion.AppDatabase
import com.example.aplicacionreciclaje.conexion.ConsejoRepository
import com.example.aplicacionreciclaje.model.Consejo
import kotlinx.coroutines.launch

class ConsejoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ConsejoRepository
    val allConsejos: LiveData<List<Consejo>>

    init {
        val consejoDao = AppDatabase.getDatabase(application).consejoDAO()
        repository = ConsejoRepository(consejoDao)
        allConsejos = repository.allConsejos
    }


    fun insert(consejo: Consejo) = viewModelScope.launch {
        repository.insert(consejo)
    }


    fun insertAll(consejos: List<Consejo>) = viewModelScope.launch {
        repository.insertAll(consejos)
    }
}
