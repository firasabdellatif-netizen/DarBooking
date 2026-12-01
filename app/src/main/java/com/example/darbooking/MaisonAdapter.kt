package com.example.darbooking

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class MaisonAdapter(context: Context, private val maisons: List<Maison>) :
    ArrayAdapter<Maison>(context, 0, maisons) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_maison, parent, false)
        val maison = maisons[position]

        // Trouver l'image dans res/drawable à partir de son nom (ex. "maison1")
        val imageId = context.resources.getIdentifier(maison.image, "drawable", context.packageName)
        val ivMaison = view.findViewById<ImageView>(R.id.ivMaison)
        if (imageId != 0) {
            ivMaison.setImageResource(imageId)
        } else {
            ivMaison.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        view.findViewById<TextView>(R.id.tvTitre).text = maison.titre
        view.findViewById<TextView>(R.id.tvVille).text = maison.ville
        view.findViewById<TextView>(R.id.tvPrix).text = "${maison.prix} DT / nuit"
        view.findViewById<TextView>(R.id.tvNote).text = "★ ${maison.note}"
        return view
    }
}