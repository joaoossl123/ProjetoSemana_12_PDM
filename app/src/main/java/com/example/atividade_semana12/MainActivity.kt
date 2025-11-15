package com.example.atividade_semana12

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ListView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewDestinos)

        val destinos = listOf(
            Destino("Internacionais", "", 0, true),

            Destino("Paris", "A cidade luz, repleta de cultura e romantismo.", R.drawable.paris),
            Destino("Tóquio", "A mistura de tradição e tecnologia japonesa.", R.drawable.toquio),
            Destino("Roma", "A capital histórica do Império Romano.", R.drawable.roma),
            Destino("New York", "A cidade que nunca dorme.", R.drawable.ny),
            Destino("Dubai", "Luxo e modernidade extrema.", R.drawable.dubai),

            Destino("Nacionais", "", 0, true),

            Destino("Rio de Janeiro", "Cristo Redentor e paisagens incríveis.", R.drawable.rio),
            Destino("Brasília", "A capital política do Brasil.", R.drawable.brasilia),
            Destino("São Paulo", "Cultura, indústria e vida urbana intensa.", R.drawable.sao_paulo),
            Destino("Paracatu", "História, tradição e riqueza cultural.", R.drawable.paracatu)
        )

        val adapter = DestinoAdapter(this, destinos)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val destino = destinos[position]

            // Impede clique em cabeçalhos
            if (destino.isHeader) return@setOnItemClickListener

            val intent = Intent(this, DetalheActivity::class.java)
            intent.putExtra("nome", destino.nome)
            intent.putExtra("descricao", destino.descricao)
            intent.putExtra("imagem", destino.imagem)

            startActivity(intent)
        }
    }
}
