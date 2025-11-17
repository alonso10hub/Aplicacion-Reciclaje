package com.example.aplicacionreciclaje

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicacionreciclaje.databinding.ActivityRegistrarReciclajeBinding
import com.example.aplicacionreciclaje.model.Reciclaje
import com.example.aplicacionreciclaje.viewmodel.ReciclajeViewModel

class RegistrarReciclajeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrarReciclajeBinding
    private val reciclajeViewModel: ReciclajeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrarReciclajeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Eesto es para actualizar los puntos en tiempo real al cambiar la cantidad , va sumando 1 punto por kilo de reciclaje
        binding.etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val numberString = s.toString().filter { it.isDigit() }
                val cantidad = numberString.toIntOrNull() ?: 0
                val puntos = cantidad * 1
                binding.tvPuntos.text = getString(R.string.registrar_has_ganado_puntos, puntos)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        binding.bottomNavigation.selectedItemId = R.id.navigation_registrar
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
                R.id.navigation_registrar -> true
                R.id.navigation_profile -> {
                    startActivity(Intent(this, PerfilActivity::class.java))
                    true
                }
                else -> false
            }
        }

        binding.btnRegistrar.setOnClickListener {
            val tipoResiduo = binding.spinnerTipoResiduo.selectedItem.toString()
            val cantidad = binding.etCantidad.text.toString().trim()

            if (cantidad.isNotEmpty()) {
                val nuevoReciclaje = Reciclaje(
                    tipo = tipoResiduo,
                    cantidad = cantidad,
                    fecha = System.currentTimeMillis()
                )
                reciclajeViewModel.insert(nuevoReciclaje)

                Toast.makeText(this, getString(R.string.registrar_toast_exito), Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, ReciclajesGuardadosActivity::class.java))

            } else {
                Toast.makeText(this, getString(R.string.registrar_toast_error_cantidad), Toast.LENGTH_SHORT).show()
            }
        }
        binding.ivBookmark.setOnClickListener {
            startActivity(Intent(this, ReciclajesGuardadosActivity::class.java))
        }
    }
}
