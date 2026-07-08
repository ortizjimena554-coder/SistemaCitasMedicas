package com.sena.sistemacitasmedicas.utils

import com.sena.sistemacitasmedicas.model.Cita
import com.sena.sistemacitasmedicas.model.Usuario

object Datos {

    val listaCitas = mutableListOf<Cita>()

    var posicionEditar = -1
    var usuario = Usuario(
        "",
        "",
        ""
    )

}