package com.example.aplicacionreciclaje.conexion

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.aplicacionreciclaje.model.Consejo
import com.example.aplicacionreciclaje.model.Reciclaje


@Database(entities = [Consejo::class, Reciclaje::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun consejoDAO(): ConsejoDAO
    abstract fun reciclajeDAO(): ReciclajeDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database.db3"
                )
                // Esto es para evitar que crashee la aplicación
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
