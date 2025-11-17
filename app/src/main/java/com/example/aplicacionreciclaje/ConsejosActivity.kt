package com.example.aplicacionreciclaje

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacionreciclaje.adapter.ConsejoAdapter
import com.example.aplicacionreciclaje.databinding.ActivityConsejosBinding
import com.example.aplicacionreciclaje.viewmodel.ConsejoViewModel

class ConsejosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConsejosBinding
    private val consejoViewModel: ConsejoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityConsejosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val adapter = ConsejoAdapter()

        binding.recyclerViewConsejos.adapter = adapter
        binding.recyclerViewConsejos.layoutManager = LinearLayoutManager(this)

        consejoViewModel.allConsejos.observe(this) { consejos ->
            // Esto es para que cuando la lista de consejos cambie, se la pasamos al adapter.
            consejos?.let { adapter.submitList(it) }
        }

        setupNavigation()
    }

    private fun setupNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.navigation_guia -> {
                    startActivity(Intent(this, GuiaReciclajeActivity::class.java))
                    true
                }
                R.id.navigation_registrar -> {
                    startActivity(Intent(this, RegistrarReciclajeActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, PerfilActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
