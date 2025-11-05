package com.example.kotlin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class TelaVerificar : AppCompatActivity() {

    private lateinit var editNumero: TextInputEditText
    private lateinit var btnVerificar: Button
    private lateinit var btnLimpar: Button
    private lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_verificar)
        editNumero = findViewById(R.id.editNumero)
        btnVerificar = findViewById(R.id.button5)
        btnLimpar = findViewById(R.id.button6)
        textResultado = findViewById(R.id.textView5)
        fun parOuImpar(n: Int): String {
            if (n % 2 == 0) {
                return "par"
            } else {
                return "ímpar"
            }
        }
        fun limparCampo() {
            editNumero.setText("")
            textResultado.text = ""
            editNumero.requestFocus()
        }
        btnVerificar.setOnClickListener {
            val n = editNumero.text?.toString()?.toIntOrNull()
            if (n == null) {
                // simples, sem muita segurança
                textResultado.text = "Digite um número válido"
            } else {
                textResultado.text = "O número $n é ${parOuImpar(n)}."
            }
        }
        btnLimpar.setOnClickListener {
            limparCampo()
        }
    }
}