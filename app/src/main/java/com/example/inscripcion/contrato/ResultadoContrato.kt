package com.example.inscripcion.contrato

import com.example.inscripcion.modelo.Estudiante

interface ResultadoContrato {

    interface Vista {
        fun mostrarResultado(nombre: String, carrera: String, promedio: String, montoFinal: String)
    }

    interface Presentador {
        fun calcularPago(estudiante: Estudiante)
    }
}