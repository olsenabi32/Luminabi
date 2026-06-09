package com.example.myapplicationproyecto

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myapplicationproyecto.databinding.ActivityDetalleMuroBinding
import kotlinx.coroutines.launch


class DetalleMuroActivity : AppCompatActivity() {
    private lateinit var binding1: ActivityDetalleMuroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding1 = ActivityDetalleMuroBinding.inflate(layoutInflater)
        setContentView(binding1.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding1.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding1.btnEliminar.visibility = View.GONE
        //Recogo el id del post que se ha clickado para mostrar su informaicon en la pantalla
        val idPost = intent.getIntExtra("EXTRA_ID_POST", -1)
        val numeroAnonimo = intent.getIntExtra("EXTRA_NUMERO_ANONIMO", 1)


        val postEncontrado = MuroAnonimoActivity.listaPostsCompleta.find { it.id == idPost }

        if (postEncontrado != null) {
            binding1.tvDetalleMuroTitulo.text = postEncontrado.title
            binding1.tvDetalleMuroCategoria.text = "Categoría: ${postEncontrado.griefType}"
            binding1.tvDetalleMuroAnonimo.text = "Publicado por: Nabi $numeroAnonimo"
            binding1.tvDetalleMuroContenido.text = postEncontrado.content

            //Recogo los datos del usuario logeado para saber si mostrar el boton de eliminar o no
            val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
            val idUsuarioLogueado = sharedPref.getInt("USER_ID", -1)

            if (idUsuarioLogueado != -1 && idUsuarioLogueado == postEncontrado.userId) {
                binding1.btnEliminar.visibility = View.VISIBLE
            }

            binding1.btnEliminar.setOnClickListener {
                eliminarPost(postEncontrado.id ?: -1)
            }

        } else {
            Toast.makeText(this,
                "Error al abrir el detalle del mensaje",
                Toast.LENGTH_SHORT).show()
            finish()
        }
    }


    private fun eliminarPost(id: Int) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.deletePost(id)
                if (response.isSuccessful) {
                    Toast.makeText(
                        this@DetalleMuroActivity,
                        "Post eliminado",
                        Toast.LENGTH_SHORT)
                        .show()
                    finish()
                } else {
                    Toast.makeText(
                        this@DetalleMuroActivity,
                        "Error al eliminar",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@DetalleMuroActivity,
                    "Error de conexión",
                    Toast.LENGTH_SHORT)
                    .show()
            }
        }

    }
}