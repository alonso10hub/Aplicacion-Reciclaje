package com.example.aplicacionreciclaje.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacionreciclaje.databinding.ConsejoItemBinding
import com.example.aplicacionreciclaje.model.Consejo

class ConsejoAdapter : ListAdapter<Consejo, ConsejoAdapter.ConsejoViewHolder>(DiffCallback) {

    // Clase interna que representa cada "fila" o "item" en la lista.
    class ConsejoViewHolder(private var binding: ConsejoItemBinding) : RecyclerView.ViewHolder(binding.root) {
        // Esta función "pinta" los datos de un consejo en el layout del item.
        fun bind(consejo: Consejo) {
            binding.tvConsejoTitle.text = consejo.titulo
            binding.tvConsejoDescription.text = consejo.descripcion
        }
    }

    // Se llama cuando RecyclerView necesita crear una nueva fila.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConsejoViewHolder {
        // Inflamos el layout de la fila (consejo_item.xml) usando ViewBinding.
        val binding = ConsejoItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ConsejoViewHolder(binding)
    }

    // Se llama para mostrar los datos en una fila específica.
    override fun onBindViewHolder(holder: ConsejoViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)
    }

    // Objeto para calcular las diferencias entre la lista vieja y la nueva de forma eficiente.
    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Consejo>() {
            override fun areItemsTheSame(oldItem: Consejo, newItem: Consejo): Boolean {
                return oldItem.idConsejo == newItem.idConsejo
            }

            override fun areContentsTheSame(oldItem: Consejo, newItem: Consejo): Boolean {
                return oldItem.titulo == newItem.titulo && oldItem.descripcion == newItem.descripcion
            }
        }
    }
}
