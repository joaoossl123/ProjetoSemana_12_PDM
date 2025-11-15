package com.example.atividade_semana12

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class DestinoAdapter(
    private val context: Context,
    private val lista: List<Destino>
) : BaseAdapter() {

    private val TYPE_HEADER = 0
    private val TYPE_ITEM = 1

    override fun getCount(): Int = lista.size

    override fun getItem(position: Int): Any = lista[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getViewTypeCount(): Int = 2

    override fun getItemViewType(position: Int): Int {
        return if (lista[position].isHeader) TYPE_HEADER else TYPE_ITEM
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val destino = lista[position]

        val viewType = getItemViewType(position)
        var view = convertView

        if (view == null) {
            val inflater = LayoutInflater.from(context)

            view = when (viewType) {
                TYPE_HEADER -> inflater.inflate(R.layout.item_header, parent, false)
                else -> inflater.inflate(R.layout.item_destino, parent, false)
            }
        }

        if (viewType == TYPE_HEADER) {
            val txtHeader = view!!.findViewById<TextView>(R.id.txtHeader)
            txtHeader.text = destino.nome
        } else {
            val img = view!!.findViewById<ImageView>(R.id.imgDestino)
            val nome = view.findViewById<TextView>(R.id.txtNome)

            img.setImageResource(destino.imagem)
            nome.text = destino.nome
        }

        return view
    }
}
