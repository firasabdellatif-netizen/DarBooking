package com.example.darbooking

import android.app.DatePickerDialog
import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ReservationActivity : AppCompatActivity() {

    private lateinit var maison: Maison
    private lateinit var btnArrivee: Button
    private lateinit var btnDepart: Button
    private lateinit var tvVoyageurs: TextView
    private lateinit var tvTotal: TextView

    private var arrivee: Calendar? = null
    private var depart: Calendar? = null
    private var voyageurs = 1
    private val format = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservation)

        @Suppress("DEPRECATION")
        val m = intent.getSerializableExtra("MAISON") as? Maison
        if (m == null) {
            finish()
            return
        }
        maison = m

        supportActionBar?.title = "Réservation"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        btnArrivee = findViewById(R.id.btnArrivee)
        btnDepart = findViewById(R.id.btnDepart)
        tvVoyageurs = findViewById(R.id.tvVoyageurs)
        tvTotal = findViewById(R.id.tvTotal)

        findViewById<TextView>(R.id.tvResTitre).text = maison.titre
        findViewById<TextView>(R.id.tvResPrix).text =
            "${maison.ville} · ${maison.prix} DT / nuit"

        btnArrivee.setOnClickListener { choisirDate(true) }
        btnDepart.setOnClickListener { choisirDate(false) }

        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            if (voyageurs > 1) {
                voyageurs--
                tvVoyageurs.text = voyageurs.toString()
            }
        }

        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            if (voyageurs < maison.capacite) {
                voyageurs++
                tvVoyageurs.text = voyageurs.toString()
            } else {
                Toast.makeText(
                    this,
                    "Capacité maximale : ${maison.capacite} voyageurs",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        findViewById<Button>(R.id.btnConfirmer).setOnClickListener { confirmer() }
    }

    private fun choisirDate(estArrivee: Boolean) {
        if (!estArrivee && arrivee == null) {
            Toast.makeText(this, "Choisis d'abord la date d'arrivée", Toast.LENGTH_SHORT).show()
            return
        }

        val aujourdhui = Calendar.getInstance()
        val dialog = DatePickerDialog(
            this,
            { _, annee, mois, jour ->
                val cal = Calendar.getInstance()
                cal.set(annee, mois, jour, 0, 0, 0)
                cal.set(Calendar.MILLISECOND, 0)

                if (estArrivee) {
                    arrivee = cal
                    btnArrivee.text = "Arrivée : ${format.format(cal.time)}"
                    // Si le départ n'est plus valide, on le réinitialise
                    val d = depart
                    if (d != null && !d.after(cal)) {
                        depart = null
                        btnDepart.text = "Choisir la date de départ"
                    }
                } else {
                    depart = cal
                    btnDepart.text = "Départ : ${format.format(cal.time)}"
                }
                mettreAJourTotal()
            },
            aujourdhui.get(Calendar.YEAR),
            aujourdhui.get(Calendar.MONTH),
            aujourdhui.get(Calendar.DAY_OF_MONTH)
        )

        // Date minimale : aujourd'hui pour l'arrivée, lendemain de l'arrivée pour le départ
        val a = arrivee
        dialog.datePicker.minDate = if (estArrivee || a == null) {
            System.currentTimeMillis() - 1000
        } else {
            a.timeInMillis + 24L * 60 * 60 * 1000
        }
        dialog.show()
    }

    private fun calculerNuits(): Int {
        val a = arrivee ?: return 0
        val d = depart ?: return 0
        val diff = d.timeInMillis - a.timeInMillis
        return Math.round(diff / 86400000.0).toInt()
    }

    private fun mettreAJourTotal() {
        val nuits = calculerNuits()
        if (nuits <= 0) {
            tvTotal.text = "Choisis tes dates pour voir le total"
        } else {
            tvTotal.text = "$nuits nuit(s) × ${maison.prix} DT = ${nuits * maison.prix} DT"
        }
    }

    private fun confirmer() {
        val a = arrivee
        val d = depart
        if (a == null || d == null) {
            Toast.makeText(this, "Choisis tes dates de séjour", Toast.LENGTH_SHORT).show()
            return
        }
        val nuits = calculerNuits()
        if (nuits <= 0) {
            Toast.makeText(this, "Le départ doit être après l'arrivée", Toast.LENGTH_SHORT).show()
            return
        }

        val prefs = getSharedPreferences("DarBookingPrefs", MODE_PRIVATE)
        val client = prefs.getString("CURRENT_USER", "voyageur") ?: "voyageur"
        val total = nuits * maison.prix

        val values = ContentValues().apply {
            put("maison_id", maison.id)
            put("titre", maison.titre)
            put("ville", maison.ville)
            put("date_arrivee", format.format(a.time))
            put("date_depart", format.format(d.time))
            put("voyageurs", voyageurs)
            put("nuits", nuits)
            put("total", total)
            put("client", client)
        }

        val db = DBHelper(this).writableDatabase
        db.insert("reservations", null, values)
        db.close()

        Toast.makeText(this, "Réservation confirmée : $total DT", Toast.LENGTH_LONG).show()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}