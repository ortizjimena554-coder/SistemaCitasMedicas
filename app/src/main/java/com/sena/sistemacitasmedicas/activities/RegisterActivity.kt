package com.sena.sistemacitasmedicas.activities

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sena.sistemacitasmedicas.R

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etContrasena = findViewById<EditText>(R.id.etContrasena)
        val etConfirmarContrasena = findViewById<EditText>(R.id.etConfirmarContrasena)
        val btnRegistrarse = findViewById<Button>(R.id.btnRegistrarse)
        val txtLogin = findViewById<TextView>(R.id.txtLogin)

        btnRegistrarse.setOnClickListener {

            val nombre = etNombre.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val contrasena = etContrasena.text.toString().trim()
            val confirmar = etConfirmarContrasena.text.toString().trim()

            if (nombre.isEmpty()) {
                etNombre.error = "Ingrese su nombre."
                etNombre.requestFocus()
                return@setOnClickListener
            }

            if (correo.isEmpty()) {
                etCorreo.error = "Ingrese su correo."
                etCorreo.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                etCorreo.error = "Ingrese un correo válido."
                etCorreo.requestFocus()
                return@setOnClickListener
            }

            if (contrasena.isEmpty()) {
                etContrasena.error = "Ingrese una contraseña."
                etContrasena.requestFocus()
                return@setOnClickListener
            }

            if (confirmar.isEmpty()) {
                etConfirmarContrasena.error = "Confirme la contraseña."
                etConfirmarContrasena.requestFocus()
                return@setOnClickListener
            }

            if (contrasena != confirmar) {
                etConfirmarContrasena.error = "Las contraseñas no coinciden."
                etConfirmarContrasena.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(this, "Usuario registrado correctamente.", Toast.LENGTH_SHORT).show()

            finish()
        }

        txtLogin.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}