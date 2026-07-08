package com.sena.sistemacitasmedicas.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sena.sistemacitasmedicas.R
import com.sena.sistemacitasmedicas.adapter.CitaAdapter
import com.sena.sistemacitasmedicas.utils.Datos

class MisCitasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mis_citas)

        val rvCitas = findViewById<RecyclerView>(R.id.rvCitas)

        rvCitas.layoutManager = LinearLayoutManager(this)
        rvCitas.adapter = CitaAdapter(Datos.listaCitas)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}