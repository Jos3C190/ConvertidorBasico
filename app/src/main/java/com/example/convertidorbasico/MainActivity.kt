package com.example.convertidorbasico

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.ArrayAdapter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los elementos del XML
        val txtCantidad = findViewById<EditText>(R.id.txtCantidad)
        val objSpinner = findViewById<Spinner>(R.id.listaConversion)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val lblResultados = findViewById<TextView>(R.id.lblResultados)

        // Opciones de conversión
        val opciones = arrayOf(
            "Kilómetros a Metros",
            "Metros a Kilómetros",
            "Metros a Centímetros",
            "Centímetros a Metros",
            "Metros a Pies",
            "Pies a Metros"
        )

        val elAdaptador = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)
        elAdaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        objSpinner.adapter = elAdaptador

        // Acción del botón Calcular
        btnCalcular.setOnClickListener {
            val opcionSeleccionada = objSpinner.selectedItemPosition
            val objCantidad = txtCantidad.text.toString()
            var cantidad: Double
            var resultado = 0.0
            var abreviatura = ""

            try {
                cantidad = objCantidad.toDouble()

                when (opcionSeleccionada) {
                    0 -> { // Kilómetros a Metros
                        resultado = cantidad * 1000
                        abreviatura = " MTS"
                    }
                    1 -> { // Metros a Kilómetros
                        resultado = cantidad / 1000
                        abreviatura = " KMS"
                    }
                    2 -> { // Metros a Centímetros
                        resultado = cantidad * 100
                        abreviatura = " CM"
                    }
                    3 -> { // Centímetros a Metros
                        resultado = cantidad / 100
                        abreviatura = " MTS"
                    }
                    4 -> { // Metros a Pies
                        resultado = cantidad * 3.28084
                        abreviatura = " FT"
                    }
                    5 -> { // Pies a Metros
                        resultado = cantidad / 3.28084
                        abreviatura = " MTS"
                    }
                }
            } catch (e: NumberFormatException) {
                lblResultados.text = "Por favor, ingresa un número válido"
                return@setOnClickListener
            }

            lblResultados.text = "Resultado: $resultado $abreviatura"
        }
    }
}
