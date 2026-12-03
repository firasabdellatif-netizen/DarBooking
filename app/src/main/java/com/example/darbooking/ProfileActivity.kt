package com.example.darbooking

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class ProfileActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        supportActionBar?.title = "Mon profil"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val prefs = getSharedPreferences("DarBookingPrefs", MODE_PRIVATE)
        val user = prefs.getString("CURRENT_USER", "voyageur") ?: "voyageur"
        val memorise = prefs.getBoolean("REMEMBER", false)

        // Nombre de réservations de l'utilisateur
        val db = DBHelper(this)
        val nb = db.getReservations(user).size
        db.close()

        findViewById<TextView>(R.id.tvProfilInitiale).text =
            user.take(1).uppercase()
        findViewById<TextView>(R.id.tvProfilNom).text = user
        findViewById<TextView>(R.id.tvProfilInfo).text = "$nb réservation(s)"
        findViewById<TextView>(R.id.tvProfilRemember).text =
            if (memorise) "Compte mémorisé sur cet appareil" else "Compte non mémorisé"

        findViewById<Button>(R.id.btnDeconnexion).setOnClickListener {
            // On retire seulement l'utilisateur courant.
            // USER et REMEMBER restent pour pré-remplir le login si la case était cochée.
            prefs.edit().remove("CURRENT_USER").apply()

            Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show()

            // On vide la pile : le bouton Retour ne ramène pas dans l'app
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}