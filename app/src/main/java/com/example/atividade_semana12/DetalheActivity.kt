package com.example.atividade_semana12

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class DetalheActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhe)

        val img = findViewById<ImageView>(R.id.imgDetalhe)
        val nome = findViewById<TextView>(R.id.txtNomeDetalhe)
        val descricao = findViewById<TextView>(R.id.txtDescricaoDetalhe)

        nome.text = intent.getStringExtra("nome")
        descricao.text = intent.getStringExtra("descricao")

        val imagem = intent.getIntExtra("imagem", 0)
        img.setImageResource(imagem)
    }
}
