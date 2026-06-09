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
import com.example.myapplicationproyecto.databinding.ActivityPerfilBinding
import kotlinx.coroutines.launch

class PerfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPerfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPerfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Recogo toda la info necesaria para plasmar la info del usuario en la pantalla
        val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
        val userId = sharedPref.getInt("USER_ID", 0)
        val username = sharedPref.getString("USER_NAME", "Usuario")

        cargarDatosUsuario(userId)

        binding.tvNombreUsuario.text = "Hola, $username"

        binding.btnGuardar.setOnClickListener {
            val mapa = hashMapOf(
                "first_name" to binding.etNombre.text.toString(),
                "last_name" to binding.etLastName.text.toString(),
                "city" to binding.etCity.text.toString(),
                "birthdate" to binding.etBirthdate.text.toString()
            )

            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.instance.updateProfile(userId, mapa)
                    if (response.isSuccessful) {
                        Toast.makeText(this@PerfilActivity, "Perfil actualizado", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@PerfilActivity, "Error al actualizar", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@PerfilActivity, "Error de conexión", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnCerrarSesion.setOnClickListener {
            //Borro las variables de sesion y redirecciono a la pantalla de login
            val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()

            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        binding.etBirthdate.setOnClickListener {
            val calendar = java.util.Calendar.getInstance()

            val datePicker = android.app.DatePickerDialog(this, { _, year, month, day ->
                val mesFormateado = String.format("%02d", month + 1)
                val diaFormateado = String.format("%02d", day)

                val fechaSeleccionada = "$year-$mesFormateado-$diaFormateado"
                binding.etBirthdate.setText(fechaSeleccionada)

            }, calendar.get(java.util.Calendar.YEAR), calendar.get(java.util.Calendar.MONTH), calendar.get(java.util.Calendar.DAY_OF_MONTH))

            datePicker.show()
        }


        binding.btnEliminarCuenta.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.instance.deleteAccount(userId)
                    if (response.isSuccessful) {
                        Toast.makeText(this@PerfilActivity, "Cuenta eliminada", Toast.LENGTH_SHORT).show()
                        //Elimino las variables de sesion y redirecciono a la pantalla de login
                        sharedPref.edit().clear().apply()
                        val intent = Intent(this@PerfilActivity, MainActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@PerfilActivity, "Error al eliminar cuenta", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun cargarDatosUsuario(userId: Int) {

        if (userId == 0) {
            Toast.makeText(this, "Error: No se encontró el ID de usuario", Toast.LENGTH_LONG).show()
            return
        }

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getUser(userId)
                if (response.isSuccessful && response.body() != null) {
                    val user = response.body()!!

                    binding.tvNombreUsuario.setText("Hola, ${user.username}")
                    binding.tvUsername.setText(user.username ?: "")
                    binding.etNombre.setText(user.first_name ?: "")
                    binding.etLastName.setText(user.last_name ?: "")
                    binding.etCity.setText(user.city ?: "")
                    binding.etBirthdate.setText(user.birthdate ?: "")
                    binding.etPassword.isEnabled = true
                    binding.etPassword.setText(user.password ?: "")
                    binding.etPassword.isEnabled = false
                }else {
                    android.util.Log.e("PERFIL_ERROR", "Respuesta fallida: ${response.code()}")
                }
            } catch (e: Exception) {
                android.util.Log.e("PERFIL_ERROR", "Excepción: ${e.message}")
                Toast.makeText(this@PerfilActivity, "Error de red", Toast.LENGTH_SHORT).show()
            }
        }
    }
}