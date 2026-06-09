package com.example.myapplicationproyecto

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplicationproyecto.databinding.ActivityMuroAnonimoBinding
import kotlinx.coroutines.launch

class MuroAnonimoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMuroAnonimoBinding
    private lateinit var adapter: MuroAdapter

    companion object {
        var listaPostsCompleta: List<Post> = emptyList()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMuroAnonimoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.recyclerMuro.layoutManager = LinearLayoutManager(this)

        adapter = MuroAdapter(emptyList())
        binding.recyclerMuro.adapter = adapter

        descargarPosts()
    }

    private fun descargarPosts(){

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getPosts()
                if (response.isSuccessful && response.body() != null) {
                    val listaReal = response.body()!!

                    listaPostsCompleta = listaReal
                    adapter = MuroAdapter(listaReal)
                    binding.recyclerMuro.adapter = adapter
                } else {
                    Toast.makeText(
                        this@MuroAnonimoActivity,
                        "Error al cargar el muro",
                        Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MuroAnonimoActivity,
                    "Error de red: No se pudo conectar",
                    Toast.LENGTH_SHORT).show()
            }
        }

        }

}