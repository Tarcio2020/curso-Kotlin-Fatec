package com.example.kotlin

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class TelaRadio : AppCompatActivity() {

    private val PRECO_CAMISA = 49.90
    private val PRECO_CALCA = 89.90
    private val PRECO_SAPATO = 149.90
    private var precoSelecionado = PRECO_CAMISA
    private var nomeSelecionado = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_radio)

        val titulo = findViewById<TextView>(R.id.textTitulo)
        val radioGroup = findViewById<RadioGroup>(R.id.rgRoupas)
        val rbCamisa = findViewById<RadioButton>(R.id.rbCamisa)
        val rbSapato = findViewById<RadioButton>(R.id.rbSapato)
        val rbCalca = findViewById<RadioButton>(R.id.rbCalca)
        val imgItem = findViewById<ImageView>(R.id.imgItem)
        val edtQtd = findViewById<EditText>(R.id.editQuantidade)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtItemInfo = findViewById<TextView>(R.id.editPrecoTotal)

        titulo.text = getString(R.string.app_title)

        // Estado inicial
        rbCamisa.isChecked = true
        precoSelecionado = PRECO_CAMISA
        nomeSelecionado = getString(R.string.camisa)
        imgItem.setImageResource(R.drawable.roupa_camisa)
        txtItemInfo.text = getString(R.string.item_info_format, nomeSelecionado, precoSelecionado)

        // Listener de troca de roupa
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbCamisa -> {
                    precoSelecionado = PRECO_CAMISA
                    nomeSelecionado = getString(R.string.camisa)
                    imgItem.setImageResource(R.drawable.roupa_camisa)
                }
                R.id.rbCalca -> {
                    precoSelecionado = PRECO_CALCA
                    nomeSelecionado = getString(R.string.calca)
                    imgItem.setImageResource(R.drawable.roupa_calca)
                }
                R.id.rbSapato -> {
                    precoSelecionado = PRECO_SAPATO
                    nomeSelecionado = getString(R.string.sapato)
                    imgItem.setImageResource(R.drawable.roupa_sapato)
                }
            }
        }

        // Botão Calcular
        btnCalcular.setOnClickListener {
            val qtd = edtQtd.text.toString().toIntOrNull() ?: 0
            val total = qtd * precoSelecionado
            txtItemInfo.text = "Item: $nomeSelecionado\nQuantidade: $qtd\nTotal: R$ %.2f".format(total)
        }
    }
}
