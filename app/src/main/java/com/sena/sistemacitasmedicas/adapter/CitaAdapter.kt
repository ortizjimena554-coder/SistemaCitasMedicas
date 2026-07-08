package com.sena.sistemacitasmedicas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sena.sistemacitasmedicas.R
import com.sena.sistemacitasmedicas.model.Cita
import android.content.Intent
import com.sena.sistemacitasmedicas.activities.AgendarCitaActivity
import com.sena.sistemacitasmedicas.utils.Datos

class CitaAdapter(
    private val listaCitas: MutableList<Cita>
) : RecyclerView.Adapter<CitaAdapter.CitaViewHolder>() {

    class CitaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtEspecialidad: TextView = itemView.findViewById(R.id.txtEspecialidad)
        val txtMedico: TextView = itemView.findViewById(R.id.txtMedico)
        val txtFecha: TextView = itemView.findViewById(R.id.txtFecha)
        val txtHora: TextView = itemView.findViewById(R.id.txtHora)
        val txtMotivo: TextView = itemView.findViewById(R.id.txtMotivo)

        val btnEditar: Button = itemView.findViewById(R.id.btnEditar)
        val btnCancelar: Button = itemView.findViewById(R.id.btnCancelar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {

        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita, parent, false)

        return CitaViewHolder(vista)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {

        val cita = listaCitas[position]

        holder.txtEspecialidad.text = "Especialidad: ${cita.especialidad}"
        holder.txtMedico.text = "Médico: ${cita.medico}"
        holder.txtFecha.text = "Fecha: ${cita.fecha}"
        holder.txtHora.text = "Hora: ${cita.hora}"
        holder.txtMotivo.text = "Motivo: ${cita.motivo}"

        holder.btnEditar.setOnClickListener {

            Datos.posicionEditar = position

            val intent = Intent(holder.itemView.context, AgendarCitaActivity::class.java)

            holder.itemView.context.startActivity(intent)

        }

        holder.btnCancelar.setOnClickListener {

            listaCitas.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, listaCitas.size)

        }
    }

    override fun getItemCount(): Int {

        return listaCitas.size

    }
}