package com.example.myapplicationproyecto

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myapplicationproyecto.databinding.ActivityAddMuroBinding
import kotlinx.coroutines.launch

class AddMuroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddMuroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddMuroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.layoutAccionFinal.visibility = View.GONE

        binding.btnPublicar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString().trim()
            val categoria = binding.etCategoria.text.toString().trim()
            val contenido = binding.etContenido.text.toString().trim()

            if (titulo.isEmpty() || categoria.isEmpty() || contenido.isEmpty()) {
                Toast.makeText(this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT).show()
            } else {
                publicarMensaje(titulo, categoria, contenido)
            }
        }

        binding.btnIrAlMuro.setOnClickListener {
            startActivity(Intent(this, MuroAnonimoActivity::class.java))
            finish()
        }
    }

    private fun publicarMensaje(tit: String, cat: String, cont: String) {
        val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
        val userIdGuardado = sharedPref.getInt("USER_ID", 1)

        lifecycleScope.launch {
            try {

                val nuevoPost = Post(
                    userId = userIdGuardado,
                    title = tit,
                    griefType = cat,
                    content = cont
                )

                val response = RetrofitClient.instance.createPost(nuevoPost)

                if (response.isSuccessful) {
                    Toast.makeText(this@AddMuroActivity,
                        "Enviado con éxito",
                        Toast.LENGTH_SHORT).show()

                    binding.btnPublicar.isEnabled = false
                    binding.etTitulo.isEnabled = false
                    binding.etCategoria.isEnabled = false
                    binding.etContenido.isEnabled = false
                    binding.layoutAccionFinal.visibility = View.VISIBLE
                    //Muestro la parte final si se ha publicado correctamente
                } else {
                    val errorBody = response.errorBody()?.string()
                    Toast.makeText(this@AddMuroActivity,
                        "Error: $errorBody",
                        Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AddMuroActivity,
                    "Error de conexión: ${e.message}",
                    Toast.LENGTH_LONG).show()
            }
        }
    }
}