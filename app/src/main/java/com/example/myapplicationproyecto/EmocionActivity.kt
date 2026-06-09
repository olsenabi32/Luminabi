package com.example.myapplicationproyecto

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplicationproyecto.databinding.ActivityEmocionBinding


class EmocionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmocionBinding

    //Recogo los circulos de la vista para poder escucharlos si han sido pulsados y mostrar los datos necesarios
    private val circulos by lazy { listOf(binding.c1, binding.c2, binding.c3, binding.c4, binding.c5) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmocionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Aqui es donde se activan los listeners de los circulos
        circulos.forEachIndexed { index, view ->
            view.setOnClickListener { marcarHasta(index) }
        }

        binding.btnIrAlMuro.setOnClickListener {
            startActivity(Intent(this, MuroAnonimoActivity::class.java))
        }
    }

    private fun marcarHasta(posicion: Int) {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE))

        //Aqui es donde se hace que el circulo aparezca como marcado con el 0.4
        // se ve mas transparente para marcar lso circulos antes del que se pulse
        circulos.forEachIndexed { index, view ->
            view.isSelected = index <= posicion
            view.alpha = if (index <= posicion) 1.0f else 0.4f
        }

        // Mapeamos los círculos 0-4 a nuestras versiones
        val version = when (posicion) {
            0 -> VersionEmocion.TRISTEZA
            1 -> VersionEmocion.REGULAR
            2 -> VersionEmocion.CALMA
            3 -> VersionEmocion.SEMIFELIZ
            4 -> VersionEmocion.FELICIDAD
            else -> null
        }

        actualizarInfo(version)
    }


    private fun actualizarInfo(version: VersionEmocion?) {
        if (version == null) {
            binding.cardSpotify.visibility = View.GONE
            return
        }

        binding.cardSpotify.visibility = View.VISIBLE
        binding.tvConsejo.text = version.consejo
        binding.tvNombreCancion.text = version.nombreCancion
        binding.tvArtista.text = version.nombreArtista

        val idImagen = resources.getIdentifier(version.nombreImagen, "drawable", packageName)
        if (idImagen != 0) {
            binding.ivPortadaCancion.setImageResource(idImagen)
        }

        // Acción al clicar en la tarjeta ir a la cancion en spotify
        binding.cardSpotify.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(version.urlCancion))
            startActivity(intent)
        }
    }
}