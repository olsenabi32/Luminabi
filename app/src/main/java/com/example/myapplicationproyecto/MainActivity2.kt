package com.example.myapplicationproyecto

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myapplicationproyecto.databinding.ActivityMain2Binding
import kotlinx.coroutines.launch

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        //Si el usuario ya esta registrado se le redirecciona al Home
        val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
        if (sharedPref.getBoolean("IS_LOGGED_IN", false)) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            return
        }

        binding.btnEntrar.setOnClickListener {
            val user = binding.etUsername.text.toString()
            val pass = binding.etPassword.text.toString()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            login(user, pass)
        }


    }


    private fun login(user: String, pass: String) {
        lifecycleScope.launch {
            try {
                val request = LoginRequest(user, pass)
                val response = RetrofitClient.instance.loginUser(request)

                if (response.isSuccessful && response.body()?.status == "success") {
                    val loginResponse = response.body()
                    val userId = loginResponse?.user?.id ?: 0

                    //Guardo el inicio de sesion para las siguientes pantallas
                    val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
                    sharedPref.edit().apply {
                        putBoolean("IS_LOGGED_IN", true)
                        putInt("USER_ID", userId)
                        putString("USER_NAME", loginResponse?.user?.username ?: user)
                        apply()
                    }

                    startActivity(Intent(this@MainActivity2, HomeActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@MainActivity2, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity2, "Error de conexión", Toast.LENGTH_SHORT).show()
            }
        }
    }

}