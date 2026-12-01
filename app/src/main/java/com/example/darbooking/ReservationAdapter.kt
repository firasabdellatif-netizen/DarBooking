package com.example.darbooking

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView

class ReservationAdapter(
    context: Context,
    private val reservations: List<Reservation>,
    private val onAnnuler: (Reservation) -> Unit
) : ArrayAdapter<Reservation>(context, 0, reservations) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_reservation, parent, false)
        val r = reservations[position]

        view.findViewById<TextView>(R.id.tvResItemTitre).text = r.titre
        view.findViewById<TextView>(R.id.tvResItemVille).text = r.ville
        view.findViewById<TextView>(R.id.tvResItemDates).text =
            "Du ${r.dateArrivee} au ${r.dateDepart}"
        view.findViewById<TextView>(R.id.tvResItemInfos).text =
            "${r.nuits} nuit(s) · ${r.voyageurs} voyageur(s)"
        view.findViewById<TextView>(R.id.tvResItemTotal).text = "${r.total} DT"

        view.findViewById<Button>(R.id.btnAnnuler).setOnClickListener {
            onAnnuler(r)
        }
        return view
    }
}