package com.example.aplicacionreciclaje

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacionreciclaje.databinding.ActivityMainBinding
import com.example.aplicacionreciclaje.model.Consejo
import com.example.aplicacionreciclaje.viewmodel.ConsejoViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewmodel: ConsejoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Esto es para ajustar el padding para las barras del sistema usando el binding
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // ESto no se usa, me equivoqué
        viewmodel.insert(
            Consejo(
                0,
                "Recicla el papel y cartón",
                "El papel y cartón son materiales reciclables que pueden ser reutilizados para fabricar nuevos productos. " +
                        "Asegúrate de separar estos materiales de otros residuos y deposítalos en los contenedores adecuados.",
                "Papel y Cartón", "Alto")
        )

    }
}
