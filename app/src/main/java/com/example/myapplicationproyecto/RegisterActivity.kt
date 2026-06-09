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
import com.example.myapplicationproyecto.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch
import java.util.Calendar

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnRegistrar.setOnClickListener {
            val user = binding.etUsername.text.toString().trim()
            val firstName = binding.etFirstName.text.toString().trim()
            val lastName = binding.etLastName.text.toString().trim()
            val city = binding.etCity.text.toString().trim()
            val birthdate = binding.etBirthdate.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()


            if (user.isEmpty() || firstName.isEmpty() || lastName.isEmpty() ||
                city.isEmpty() || birthdate.isEmpty() || pass.isEmpty()) {

                Toast.makeText(
                    this, "Por favor, rellena todos los campos obligatorios",
                    Toast.LENGTH_SHORT).show()

                return@setOnClickListener
            }

            if (pass.length < 8) {

                Toast.makeText(this,
                    "La contraseña debe tener mínimo 8 caracteres",
                    Toast.LENGTH_SHORT).show()

                return@setOnClickListener
            }

            ejecutarRegistro(user, firstName, lastName, city, birthdate, pass)
        }


        binding.etBirthdate.setOnClickListener {
            val calendar = Calendar.getInstance()

            val datePicker = android.app.DatePickerDialog(this, { _, year, month, day ->

                val mesFormateado = String.format("%02d", month + 1)
                val diaFormateado = String.format("%02d", day)

                val fechaSeleccionada = "$year-$mesFormateado-$diaFormateado"
                binding.etBirthdate.setText(fechaSeleccionada)

            }, calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH))

            datePicker.show()
        }
    }

    private fun ejecutarRegistro(user: String, first: String, last: String, city: String, birthdate: String, pass: String) {
        lifecycleScope.launch {
            try {
                // Empaquetamos en el saco del HashMap TODOS los datos reales que la API exige
                val datosRegistro = hashMapOf(
                    "username" to user,
                    "first_name" to first,
                    "last_name" to last,
                    "city" to city,
                    "birthdate" to birthdate,
                    "password" to pass
                )

                val response = RetrofitClient.instance.registerUser(datosRegistro)

                if (response.isSuccessful && response.body() != null) {
                    val nuevoUsuario = response.body()?.user

                    if (nuevoUsuario != null) {
                        // Aqui guardamos la sesion en el sharedpref para las siguientes pantallas
                        val sharedPref = getSharedPreferences("MisDatosApp", Context.MODE_PRIVATE)
                        sharedPref.edit().apply {
                            putBoolean("IS_LOGGED_IN", true)
                            putInt("USER_ID", nuevoUsuario.id)
                            putString("USER_NAME", nuevoUsuario.username)
                            apply()
                        }

                        Toast.makeText(this@RegisterActivity,
                            "¡Te has registrado con éxito! Bienvenido",
                            Toast.LENGTH_LONG).show()

                        val intent = Intent(this@RegisterActivity, HomeActivity::class.java)
                        startActivity(intent)
                        finish()

                    } else {
                        Toast.makeText(this@RegisterActivity,
                            "Error: El servidor no devolvió los datos del usuario",
                            Toast.LENGTH_LONG).show()
                        binding.btnRegistrar.isEnabled = true
                    }

                } else {
                    // El servidor devolvió un error
                    val errorRaw = response.errorBody()?.string() ?: "Error desconocido"
                    Toast.makeText(this@RegisterActivity,
                        "Fallo: $errorRaw",
                        Toast.LENGTH_LONG).show()
                    binding.btnRegistrar.isEnabled = true
                }
            } catch (e: Exception) {
                // Error de red
                Toast.makeText(this@RegisterActivity,
                    "No se pudo conectar con el servidor",
                    Toast.LENGTH_SHORT).show()
                binding.btnRegistrar.isEnabled = true
            }
        }
    }
}