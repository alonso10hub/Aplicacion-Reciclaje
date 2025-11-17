package com.example.aplicacionreciclaje

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacionreciclaje.databinding.ActivityInicioBinding
import com.example.aplicacionreciclaje.model.Consejo
import com.example.aplicacionreciclaje.viewmodel.ConsejoViewModel

class InicioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInicioBinding
    private val consejoViewModel: ConsejoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityInicioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       // Esto es para insertar todos los consejos en una sola operación
        val listaConsejos = listOf(
            Consejo(1, "Recicla el papel y cartón", "El papel y cartón son materiales reciclables que pueden ser reutilizados para fabricar nuevos productos. Asegúrate de separar estos materiales de otros residuos y deposítalos en los contenedores adecuados.", "Papel y Cartón", "Alto"),
            Consejo(2, "Limpieza de envases", "Enjuaga botellas y envases para evitar que la comida contamine otros materiales.", "Plástico", "Alto"),
            Consejo(3, "Aplastar botellas", "Reducir el volumen mejora la eficiencia del transporte y procesamiento.", "Plástico", "Medio"),
            Consejo(4, "Evitar plásticos de un solo uso", "Usa bolsas, botellas y recipientes reutilizables para disminuir residuos.", "Plástico", "Alto"),
            Consejo(5, "Reciclar solo frascos y botellas", "Deposita únicamente vidrio de envases, evitando cerámica, espejos o cristal.", "Vidrio", "Alto"),
            Consejo(6, "Quitar tapas", "Retira tapas metálicas o plásticas y colócalas en su contenedor correspondiente.", "Vidrio", "Medio"),
            Consejo(7, "Evitar papel sucio", "No deposites papel manchado de grasa, ya que no puede reciclarse.", "Papel y cartón", "Alto"),
            Consejo(8, "Doblar cajas", "Aplasta o pliega cartones para optimizar espacio en el contenedor.", "Papel y cartón", "Bajo"),
            Consejo(9, "Llevar a puntos limpios", "Los aparatos electrónicos deben desecharse en centros especializados para evitar contaminación tóxica.", "Electrónicos", "Alto"),
            Consejo(10, "Reutilizar antes de desechar", "Dona o repara dispositivos que todavía funcionan.", "Electrónicos", "Medio"),
            Consejo(11, "Donar prendas en buen estado", "Permite prolongar su vida útil y reduce la producción de ropa nueva.", "Ropa", "Alto"),
            Consejo(12, "Usar contenedores textiles", "Deposita ropa dañada para que se convierta en nuevos materiales.", "Ropa", "Medio"),
            Consejo(13, "Llevarlas a contenedores especiales", "Evita la liberación de metales pesados al ambiente.", "Pilas", "Alto"),
            Consejo(14, "Cubrir polos antes de almacenarlas", "Ayuda a evitar cortocircuitos mientras las guardas o transportas.", "Pilas", "Bajo")
        )
        consejoViewModel.insertAll(listaConsejos)
        // ----------------------------------------------------------------------

        binding.btnComenzar.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
        binding.btnHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
        binding.btnPerfil.setOnClickListener {
            val intent = Intent(this, PerfilActivity::class.java)
            startActivity(intent)
        }
        binding.btnGuiaReciclaje.setOnClickListener {
            val intent = Intent(this, GuiaReciclajeActivity::class.java)
            startActivity(intent)
        }
        binding.btnRegistrarReciclaje2.setOnClickListener {
            val intent = Intent(this, RegistrarReciclajeActivity::class.java)
            startActivity(intent)
        }
    }
}
