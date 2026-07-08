package com.sena.sistemacitasmedicas.model

data class Cita(
    var especialidad: String,
    var medico: String,
    var fecha: String,
    var hora: String,
    var motivo: String
)