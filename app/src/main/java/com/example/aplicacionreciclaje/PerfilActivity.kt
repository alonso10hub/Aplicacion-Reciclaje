package com.example.aplicacionreciclaje

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicacionreciclaje.databinding.ActivityPerfilBinding
import com.example.aplicacionreciclaje.viewmodel.ReciclajeViewModel

class PerfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPerfilBinding
    private val reciclajeViewModel: ReciclajeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPerfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupNavigation()

        binding.btnAcercaDe.setOnClickListener {
            val intent = Intent(this, AcercaDeActivity::class.java)
            startActivity(intent)
        }

        binding.btnRegistrarReciclaje.setOnClickListener {
            val intent = Intent(this, RegistrarReciclajeActivity::class.java)
            startActivity(intent)
        }

        binding.btnVerReciclajes.setOnClickListener {
            startActivity(Intent(this, ReciclajesGuardadosActivity::class.java))
        }
    }

    private fun setupObservers() {
        reciclajeViewModel.reciclajesCount.observe(this) { count ->
            val totalReciclajes = count ?: 0
            binding.textView10.text = getString(R.string.perfil_reciclajes_registrados, totalReciclajes)
        }

        reciclajeViewModel.totalPuntos.observe(this) { puntos ->
            val totalPuntos = puntos ?: 0
            binding.textView12.text = getString(R.string.perfil_puntos_registrados, totalPuntos)
        }
    }

    private fun setupNavigation() {
        binding.bottomNavigation.selectedItemId = R.id.navigation_profile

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
                R.id.navigation_profile -> true // Ya estamos aquí
                else -> false
            }
        }
    }
}
