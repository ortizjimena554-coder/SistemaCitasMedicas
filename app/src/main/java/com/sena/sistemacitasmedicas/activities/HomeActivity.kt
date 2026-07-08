package com.sena.sistemacitasmedicas.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sena.sistemacitasmedicas.R

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val btnAgendar = findViewById<Button>(R.id.btnAgendar)
        val btnMisCitas = findViewById<Button>(R.id.btnMisCitas)
        val btnPerfil = findViewById<Button>(R.id.btnPerfil)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)

        btnAgendar.setOnClickListener {
            startActivity(Intent(this, AgendarCitaActivity::class.java))
        }

        btnMisCitas.setOnClickListener {
            startActivity(Intent(this, MisCitasActivity::class.java))
        }
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, PerfilActivity::class.java))
        }
        btnCerrarSesion.setOnClickListener {

            val intent = Intent(this, LoginActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            finish()

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}