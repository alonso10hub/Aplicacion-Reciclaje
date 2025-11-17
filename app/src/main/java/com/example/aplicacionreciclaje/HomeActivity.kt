package com.example.aplicacionreciclaje

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicacionreciclaje.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVerPuntos.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:40.416775,-3.703790?q=puntos de reciclaje")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapIntent)
        }
        binding.btnVerConsejos.setOnClickListener {
            val intent = Intent(this, ConsejosActivity::class.java)
            startActivity(intent)
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    true
                }
                R.id.navigation_guia -> {
                    val intent = Intent(this, GuiaReciclajeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_registrar -> {
                    val intent = Intent(this, RegistrarReciclajeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_profile -> {
                    val intent = Intent(this, PerfilActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }
}
