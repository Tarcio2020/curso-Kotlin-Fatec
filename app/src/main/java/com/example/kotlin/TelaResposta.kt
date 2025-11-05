package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TelaResposta : AppCompatActivity() {

    companion object{
        const val EXTRA_NOME = "EXTRA_NOME"
        const val EXTRA_TEL = "EXTRA_TEL"
        const val EXTRA_EMAIL = "EXTRA_EMAIL"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_resposta)

        var textResposta = findViewById<TextView>(R.id.textResposta)
        var buttonMostrar =  findViewById<Button>(R.id.buttonMostrar)

        val extras = intent.extras

        val nome = extras?.getString(EXTRA_NOME).orEmpty()
        val tel = extras?.getString(EXTRA_TEL).orEmpty()
        val email = extras?.getString(EXTRA_EMAIL).orEmpty()

        textResposta.text = "Nome: $nome\n Email: $email\n Telefone: $tel "

        buttonMostrar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Dados Informados!!!")
                .setMessage("Nome: $nome\nEmail: $email\nTel: $tel")
                .setPositiveButton("OK", null)
                .show()
            val intent = Intent(this, TelaVerificar::class.java)
            startActivity(intent)
        }
    }
}