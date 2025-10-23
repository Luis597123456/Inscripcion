package com.example.inscripcion.presentador

import com.example.inscripcion.contrato.PrincipalContrato
import com.example.inscripcion.modelo.Estudiante

class PrincipalPresentador(private val vista: PrincipalContrato.Vista) : PrincipalContrato.Presentador {

    override fun enviarDatos(nombre: String, matricula: String, carrera: String, promedio: String) {
        if (nombre.isEmpty() || matricula.isEmpty() || promedio.isEmpty()) {
            vista.mostrarError("Todos los campos son obligatorios")
            return
        }

        val prom = promedio.toDoubleOrNull()
        if (prom == null || prom < 0 || prom > 10) {
            vista.mostrarError("Promedio no válido (0-10)")
            return
        }

        val estudiante = Estudiante(nombre, matricula, carrera, prom)
        vista.irAResultado(estudiante)
    }
}