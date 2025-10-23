package com.example.inscripcion.contrato

import com.example.inscripcion.modelo.Estudiante

interface PrincipalContrato {

    interface Vista {
        fun mostrarError(mensaje: String)
        fun irAResultado(estudiante: Estudiante)
    }

    interface Presentador {
        fun enviarDatos(nombre: String, matricula: String, carrera: String, promedio: String)
    }
}