package com.example.aplicacionreciclaje.conexion

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.aplicacionreciclaje.model.Consejo

@Dao
interface ConsejoDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(consejo: Consejo)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(consejos: List<Consejo>)

    @Update
    suspend fun update(consejo: Consejo)

    @Delete
    suspend fun delete(consejo: Consejo)

    @Query("SELECT * FROM consejo ORDER BY titulo ASC")
    fun getAll(): LiveData<List<Consejo>>

    @Query("SELECT * FROM consejo WHERE id_consejo = :id")
    fun getConsejoById(id: Int): LiveData<Consejo>
}
