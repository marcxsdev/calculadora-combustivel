package com.example.calculadoracombustvel

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Identificar os componentes do Layout
        val editPrecoAlcool = findViewById<EditText>(R.id.editPrecoAlcool)
        val editPrecoGasolina = findViewById<EditText>(R.id.editPrecoGasolina)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val textResultado = findViewById<TextView>(R.id.textResultado)

        // Configurar o clique do botão
        btnCalcular.setOnClickListener {
            val precoAlcool = editPrecoAlcool.text.toString()
            val precoGasolina = editPrecoGasolina.text.toString()

            // Validação de Campos vazios
            if (precoAlcool.isEmpty() || precoGasolina.isEmpty()) {
                textResultado.text = getString(R.string.erro_vazio)
            } else {
                // Converter para número para poder calcular
                val valorAlcool = precoAlcool.toDouble()
                val valorGasolina = precoGasolina.toDouble()

                // Validação para valores maiores que zero
                if (valorAlcool <= 0 || valorGasolina <= 0) {
                    textResultado.text = getString(R.string.erro_zero)
                } else {
                    // Cálculo do índice
                    val indice = valorAlcool / valorGasolina

                    // resultado
                    if (indice < 0.70) {
                        textResultado.text = getString(R.string.resultado_etanol)
                    } else {
                        textResultado.text = getString(R.string.resultado_gasolina)
                    }
                }
            }
        }
    }
}