package com.example.myapplicationproyecto

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplicationproyecto.databinding.ActivityEtapasBinding
import kotlinx.coroutines.launch

class EtapasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEtapasBinding
    private lateinit var adapter: EtapasAdapter

    // Guardamos la lista en un companion object para que sea accesible desde el detalle
    companion object {
        var listaEtapasCompleta: List<EtapaDuelo> = emptyList()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEtapasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.recyclerEtapas.layoutManager = LinearLayoutManager(this)

        adapter = EtapasAdapter(emptyList())
        binding.recyclerEtapas.adapter = adapter

        descargarEtapas()
    }

    private fun descargarEtapas(){
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getGriefStages()

                if (response.isSuccessful && response.body() != null) {
                    val listaReal = response.body()!!

                    listaEtapasCompleta = listaReal
                    adapter = EtapasAdapter(listaReal)
                    binding.recyclerEtapas.adapter = adapter

                } else {
                    Toast.makeText(this@EtapasActivity,
                        "Error en la respuesta del servidor",
                        Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@EtapasActivity,
                    "Error de red: No se pudo conectar",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}