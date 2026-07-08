package com.sena.sistemacitasmedicas.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.sena.sistemacitasmedicas.utils.Datos
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sena.sistemacitasmedicas.R

class PerfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)

        val btnGuardarPerfil = findViewById<Button>(R.id.btnGuardarPerfil)
        etNombre.setText(Datos.usuario.nombre)
        etCorreo.setText(Datos.usuario.correo)
        etTelefono.setText(Datos.usuario.telefono)
        btnGuardarPerfil.setOnClickListener {

            if (etNombre.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (etCorreo.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Ingrese el correo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (etTelefono.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Ingrese el teléfono", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Datos.usuario.nombre = etNombre.text.toString()
            Datos.usuario.correo = etCorreo.text.toString()
            Datos.usuario.telefono = etTelefono.text.toString()

            Toast.makeText(
                this,
                "Perfil actualizado correctamente",
                Toast.LENGTH_SHORT
            ).show()

            finish()

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}