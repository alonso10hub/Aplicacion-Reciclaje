package com.example.aplicacionreciclaje.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacionreciclaje.R
import com.example.aplicacionreciclaje.databinding.ReciclajeItemBinding
import com.example.aplicacionreciclaje.model.Reciclaje
import java.text.SimpleDateFormat
import java.util.*

class ReciclajeAdapter : ListAdapter<Reciclaje, ReciclajeAdapter.ReciclajeViewHolder>(DiffCallback) {

    class ReciclajeViewHolder(private var binding: ReciclajeItemBinding) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

        fun bind(reciclaje: Reciclaje) {
            val context = binding.root.context
            binding.tvTipoReciclaje.text = reciclaje.tipo
            binding.tvCantidadReciclaje.text = context.getString(R.string.reciclaje_item_cantidad, reciclaje.cantidad)
            binding.tvFechaReciclaje.text = dateFormat.format(Date(reciclaje.fecha))

            val iconRes = when (reciclaje.tipo) {
                context.getString(R.string.category_plastic) -> R.drawable.plastico
                context.getString(R.string.category_glass) -> R.drawable.vidrio
                context.getString(R.string.category_paper) -> R.drawable.papel
                context.getString(R.string.category_clothes) -> R.drawable.ropa
                context.getString(R.string.category_electronics) -> R.drawable.electronicos
                context.getString(R.string.category_batteries) -> R.drawable.pilas
                else -> R.drawable.ic_recycle_placeholder
            }
            binding.ivIconoTipo.setImageResource(iconRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReciclajeViewHolder {
        val binding = ReciclajeItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReciclajeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReciclajeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Reciclaje>() {
            override fun areItemsTheSame(oldItem: Reciclaje, newItem: Reciclaje): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Reciclaje, newItem: Reciclaje): Boolean {
                return oldItem == newItem
            }
        }
    }
}
