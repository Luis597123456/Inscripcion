package com.example.inscripcion.vista

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import com.example.inscripcion.contrato.ResultadoContrato
import com.example.inscripcion.modelo.Estudiante
import com.example.inscripcion.presentador.ResultadoPresentador

class ResultadoActivity : AppCompatActivity(), ResultadoContrato.Vista {

    private lateinit var presentador: ResultadoPresentador
    private lateinit var txtNombre: TextView
    private lateinit var txtCarrera: TextView
    private lateinit var txtPromedio: TextView
    private lateinit var txtMontoFinal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        presentador = ResultadoPresentador(this)

        txtNombre = findViewById(R.id.txtNombre)
        txtCarrera = findViewById(R.id.txtCarrera)
        txtPromedio = findViewById(R.id.txtPromedio)
        txtMontoFinal = findViewById(R.id.txtMontoFinal)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val matricula = intent.getStringExtra("matricula") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        val estudiante = Estudiante(nombre, matricula, carrera, promedio)
        presentador.calcularPago(estudiante)
    }

    override fun mostrarResultado(nombre: String, carrera: String, promedio: String, montoFinal: String) {
        txtNombre.text = "Nombre: $nombre"
        txtCarrera.text = "Carrera: $carrera"
        txtPromedio.text = "Promedio: $promedio"
        txtMontoFinal.text = "Monto a pagar: $montoFinal"
    }
}