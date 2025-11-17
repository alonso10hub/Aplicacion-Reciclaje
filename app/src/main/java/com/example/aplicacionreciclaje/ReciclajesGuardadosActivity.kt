package com.example.aplicacionreciclaje

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacionreciclaje.adapter.ReciclajeAdapter
import com.example.aplicacionreciclaje.databinding.ActivityReciclajesGuardadosBinding
import com.example.aplicacionreciclaje.viewmodel.ReciclajeViewModel

class ReciclajesGuardadosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReciclajesGuardadosBinding
    private val reciclajeViewModel: ReciclajeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityReciclajesGuardadosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Esto es para configurar la Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Volver atrás
        }

        val adapter = ReciclajeAdapter()
        binding.recyclerViewReciclajes.adapter = adapter
        binding.recyclerViewReciclajes.layoutManager = LinearLayoutManager(this)

        reciclajeViewModel.allReciclajes.observe(this) { reciclajes ->
            if (reciclajes.isNullOrEmpty()) {
                // Si la lista está vacía, muestra el mensaje y oculta el RecyclerView
                binding.recyclerViewReciclajes.visibility = View.GONE
                binding.tvEmptyState.visibility = View.VISIBLE
            } else {
                // Si hay datos, oculta el mensaje y muestra la lista
                binding.recyclerViewReciclajes.visibility = View.VISIBLE
                binding.tvEmptyState.visibility = View.GONE
                adapter.submitList(reciclajes)
            }
        }
    }
}
