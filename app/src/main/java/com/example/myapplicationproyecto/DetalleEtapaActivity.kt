package com.example.myapplicationproyecto

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplicationproyecto.databinding.ActivityDetalleEtapaBinding
import androidx.core.graphics.toColorInt

class DetalleEtapaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleEtapaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleEtapaBinding.inflate(layoutInflater)
        setContentView(binding.root)


        //Recogemos el id de la etapa y el color que hemos pasado pro el intent
        val idEtapa = intent.getIntExtra("EXTRA_ID_ETAPA", -1)
        val colorHex = intent.getStringExtra("EXTRA_COLOR_HEX") ?: "#FFFFFF"
        val etapaEncontrada = EtapasActivity.listaEtapasCompleta.find { it.id == idEtapa }

        if (etapaEncontrada != null) {
            binding.tvDetalleTitulo.text = etapaEncontrada.title
            binding.tvDetalleLarga.text = etapaEncontrada.longDescription
            binding.tvDetalleSintomas.text = etapaEncontrada.symptoms ?: "Sin síntomas registrados"
            binding.tvDetalleConsejos.text = etapaEncontrada.advice ?: "Sin consejos registrados"

            try {
                binding.rootLayout.setBackgroundColor(colorHex.toColorInt())
            } catch (e: Exception) {
                binding.rootLayout.setBackgroundColor(Color.WHITE)
            }
        } else {
            Toast.makeText(this,
                "Error al cargar los detalles",
                Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}