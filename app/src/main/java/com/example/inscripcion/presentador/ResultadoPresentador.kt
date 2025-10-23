package com.example.inscripcion.presentador

import com.example.inscripcion.contrato.ResultadoContrato
import com.example.inscripcion.modelo.Estudiante

class ResultadoPresentador(private val vista: ResultadoContrato.Vista) : ResultadoContrato.Presentador {

    override fun calcularPago(estudiante: Estudiante) {
        val montoBase = 1000.0
        val montoFinal = when {
            estudiante.promedio >= 9.5 -> montoBase * 0.6
            estudiante.promedio >= 8.5 -> montoBase * 0.8
            else -> montoBase
        }

        vista.mostrarResultado(
            estudiante.nombre,
            estudiante.carrera,
            estudiante.promedio.toString(),
            String.format("$%.2f", montoFinal)
        )
    }
}