package com.example.kotlin

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edit1 = findViewById<EditText>(R.id.edit1)
        val edit2 = findViewById<EditText>(R.id.edit2)
        val btn1 = findViewById<Button>(R.id.btn1)
        val resultado = findViewById<TextView>(R.id.resultado)

        btn1.setOnClickListener {
            try {
                val valor1 = edit1.text.toString().toDouble()
                val valor2 = edit2.text.toString().toDouble()

                val total = valor2 + valor1
                resultado.text = total.toString()
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor valido", Toast.LENGTH_SHORT).show()
            }

        }


    }
}