package com.sena.sistemacitasmedicas.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sena.sistemacitasmedicas.R
import android.content.Intent
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import com.sena.sistemacitasmedicas.model.Cita
import com.sena.sistemacitasmedicas.utils.Datos
import com.sena.sistemacitasmedicas.repository.CitaRepository
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import java.util.Calendar

class AgendarCitaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agendar_cita)
        val spEspecialidad = findViewById<Spinner>(R.id.spEspecialidad)
        val spMedico = findViewById<Spinner>(R.id.spMedico)
        val spFecha = findViewById<Button>(R.id.btnFecha)
        val spHora = findViewById<Button>(R.id.btnHora)
        val etMotivo = findViewById<EditText>(R.id.etMotivo)
        val btnAgendarCita = findViewById<Button>(R.id.btnAgendarCita)

        val especialidades = arrayOf(
            "Medicina General",
            "Odontología",
            "Pediatría",
            "Cardiología"
        )
        val medicosGeneral = arrayOf(
            "Dr. Juan Martínez",
            "Dra. Laura Torres"
        )

        val medicosOdontologia = arrayOf(
            "Dr. Andrés Rojas",
            "Dra. Natalia Gómez"
        )

        val medicosPediatria = arrayOf(
            "Dra. Sandra López",
            "Dr. Felipe Ruiz"
        )

        val medicosCardiologia = arrayOf(
            "Dr. Carlos Ramírez",
            "Dra. Ana Gómez"
        )

        spEspecialidad.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            especialidades
        )

        spEspecialidad.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {

                override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {

                    val listaMedicos = when (position) {

                        0 -> medicosGeneral
                        1 -> medicosOdontologia
                        2 -> medicosPediatria
                        else -> medicosCardiologia

                    }

                    spMedico.adapter = ArrayAdapter(
                        this@AgendarCitaActivity,
                        android.R.layout.simple_spinner_dropdown_item,
                        listaMedicos
                    )
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {

                }
            }
        if (Datos.posicionEditar != -1) {

            val cita = Datos.listaCitas[Datos.posicionEditar]

            spEspecialidad.setSelection(especialidades.indexOf(cita.especialidad))

            spFecha.text = cita.fecha

            spHora.text = cita.hora

            etMotivo.setText(cita.motivo)

        }
        val calendario = Calendar.getInstance()

        spFecha.setOnClickListener {

            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->

                    spFecha.text = "$dayOfMonth/${month + 1}/$year"

                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
            )

            datePicker.datePicker.minDate = System.currentTimeMillis() - 1000

            datePicker.show()

        }
        spHora.setOnClickListener {

            TimePickerDialog(
                this,
                { _, hourOfDay, minute ->

                    var hora = hourOfDay
                    val amPm: String

                    if (hora >= 12) {
                        amPm = "PM"
                        if (hora > 12) hora -= 12
                    } else {
                        amPm = "AM"
                        if (hora == 0) hora = 12
                    }

                    spHora.text = String.format("%02d:%02d %s", hora, minute, amPm)

                },
                calendario.get(Calendar.HOUR_OF_DAY),
                calendario.get(Calendar.MINUTE),
                false

            ).show()

        }
        btnAgendarCita.setOnClickListener {

            if (etMotivo.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Ingrese el motivo de la cita", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (spFecha.text.toString() == "Seleccionar fecha") {
                Toast.makeText(this, "Seleccione una fecha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (spHora.text.toString() == "Seleccionar hora") {
                Toast.makeText(this, "Seleccione una hora", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cita = Cita(
                especialidad = spEspecialidad.selectedItem.toString(),
                medico = spMedico.selectedItem.toString(),
                fecha = spFecha.text.toString(),
                hora = spHora.text.toString(),
                motivo = etMotivo.text.toString()
            )

            if (Datos.posicionEditar == -1) {

                Datos.listaCitas.add(cita)

                Toast.makeText(
                    this,
                    "Cita agendada correctamente",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Datos.listaCitas[Datos.posicionEditar] = cita

                Datos.posicionEditar = -1

                Toast.makeText(
                    this,
                    "Cita actualizada correctamente",
                    Toast.LENGTH_SHORT
                ).show()

            }

            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}