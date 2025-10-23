package com.example.inscripcion.vista

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import com.example.inscripcion.contrato.PrincipalContrato
import com.example.inscripcion.modelo.Estudiante
import com.example.inscripcion.presentador.PrincipalPresentador

class PrincipalActivity : AppCompatActivity(), PrincipalContrato.Vista {

    private lateinit var presentador: PrincipalPresentador
    private lateinit var edtNombre: EditText
    private lateinit var edtMatricula: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spinnerCarrera: Spinner
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        presentador = PrincipalPresentador(this)

        edtNombre = findViewById(R.id.edtNombre)
        edtMatricula = findViewById(R.id.edtMatricula)
        edtPromedio = findViewById(R.id.edtPromedio)
        spinnerCarrera = findViewById(R.id.spinnerCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        val carreras = arrayOf(
            "Ingeniería en TI",
            "Diseño Digital",
            "Administración",
            "Ciencias de la Comunicación",
            "Derecho",
            "Idiomas"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spinnerCarrera.adapter = adapter

        btnEnviar.setOnClickListener {
            presentador.enviarDatos(
                edtNombre.text.toString(),
                edtMatricula.text.toString(),
                spinnerCarrera.selectedItem.toString(),
                edtPromedio.text.toString()
            )
        }
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun irAResultado(estudiante: Estudiante) {
        val intent = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("nombre", estudiante.nombre)
            putExtra("matricula", estudiante.matricula)
            putExtra("carrera", estudiante.carrera)
            putExtra("promedio", estudiante.promedio)
        }
        startActivity(intent)
    }
}
