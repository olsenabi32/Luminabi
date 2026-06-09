package com.example.myapplicationproyecto

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplicationproyecto.databinding.ItemEtapasBinding
import androidx.core.graphics.toColorInt

class EtapasAdapter(private val etapas: List<EtapaDuelo>)
    : RecyclerView.Adapter<EtapasAdapter.EtapasViewHolder>() {

        //Una lista con los colores de cada etapa
    private val coloresPastel = listOf(
        "#E1BEE7",
        "#A65FB0",
        "#F3E5F5",
        "#9CAEB8",
        "#BBE5F0"
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EtapasViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemEtapasBinding.inflate(layoutInflater, parent, false)
        return EtapasViewHolder(binding)
    }

    override fun getItemCount(): Int = etapas.size

    override fun onBindViewHolder(holder: EtapasViewHolder, position: Int) {
        val colorHex = coloresPastel[position % coloresPastel.size]
        holder.bind(etapas[position], colorHex)
    }

    class EtapasViewHolder(private val binding: ItemEtapasBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(etapa: EtapaDuelo, colorHex: String) {
            binding.tvNombreEtapa.text = etapa.title
            binding.tvMiniDescripcion.text = etapa.shortDescription
            binding.cvContenedorEtapa.setCardBackgroundColor(colorHex.toColorInt())

            itemView.setOnClickListener {
                val intent = Intent(itemView.context, DetalleEtapaActivity::class.java)
                intent.putExtra("EXTRA_ID_ETAPA", etapa.id)
                intent.putExtra("EXTRA_COLOR_HEX", colorHex)

                itemView.context.startActivity(intent)
            }
        }
    }
}