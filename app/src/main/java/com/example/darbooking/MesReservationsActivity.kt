package com.example.darbooking

import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MesReservationsActivity : AppCompatActivity() {

    private lateinit var db: DBHelper
    private lateinit var listView: ListView
    private lateinit var tvVide: TextView
    private var client = "voyageur"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mes_reservations)

        supportActionBar?.title = "Mes réservations"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        listView = findViewById(R.id.listViewReservations)
        tvVide = findViewById(R.id.tvVide)
        db = DBHelper(this)

        val prefs = getSharedPreferences("DarBookingPrefs", MODE_PRIVATE)
        client = prefs.getString("CURRENT_USER", "voyageur") ?: "voyageur"
    }

    override fun onResume() {
        super.onResume()
        chargerReservations()
    }

    private fun chargerReservations() {
        val reservations = db.getReservations(client)

        if (reservations.isEmpty()) {
            listView.visibility = android.view.View.GONE
            tvVide.visibility = android.view.View.VISIBLE
        } else {
            tvVide.visibility = android.view.View.GONE
            listView.visibility = android.view.View.VISIBLE
        }

        listView.adapter = ReservationAdapter(this, reservations) { reservation ->
            confirmerAnnulation(reservation)
        }
    }

    private fun confirmerAnnulation(reservation: Reservation) {
        AlertDialog.Builder(this)
            .setTitle("Annuler la réservation ?")
            .setMessage("${reservation.titre} (${reservation.dateArrivee} → ${reservation.dateDepart})")
            .setPositiveButton("Oui, annuler") { _, _ ->
                db.annulerReservation(reservation.id)
                Toast.makeText(this, "Réservation annulée", Toast.LENGTH_SHORT).show()
                chargerReservations()
            }
            .setNegativeButton("Non", null)
            .show()
    }

    override fun onDestroy() {
        db.close()
        super.onDestroy()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}