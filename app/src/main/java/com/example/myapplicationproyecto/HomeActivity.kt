package com.example.myapplicationproyecto

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myapplicationproyecto.databinding.ActivityHomeBinding
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private  lateinit var binding: ActivityHomeBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        // Desactivar el modo noche por defecto para que lso colores de la aplicacion se vean mucho mas bonitos
        androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
            androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)
        binding= ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Rescatamos los datos del usuario logeado del sharedpreferences
        val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
        val nombreUsuario = sharedPref.getString("USER_NAME", "Invitado") ?: "Invitado"


        if (!nombreUsuario.isNullOrEmpty()) {
            binding.tvBienvenida.text = "Hola, $nombreUsuario"
        } else {
            binding.tvBienvenida.text = "Hola, Usuario"
        }

        binding.btnAnadirEntrada.setOnClickListener {
            val intent = Intent(this, AddMuroActivity::class.java)
            startActivity(intent)
        }

        binding.btnVerMuro.setOnClickListener {
            val intent = Intent(this, MuroAnonimoActivity::class.java)
            startActivity(intent)
        }

        binding.cardEtapas.setOnClickListener {
            val intent= Intent(this, EtapasActivity::class.java)
            startActivity(intent)
        }


        binding.cardPerfil.setOnClickListener {
            val intent= Intent(this, PerfilActivity::class.java)
            startActivity(intent)
        }

        binding.cardEmociones.setOnClickListener {
            val intent= Intent(this, EmocionActivity::class.java)
            startActivity(intent)
        }


    }


}