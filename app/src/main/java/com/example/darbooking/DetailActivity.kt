package com.example.darbooking

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Récupérer la maison envoyée par MainActivity
        @Suppress("DEPRECATION")
        val maison = intent.getSerializableExtra("MAISON") as? Maison
        if (maison == null) {
            Toast.makeText(this, "Maison introuvable", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Flèche de retour dans la barre du haut
        supportActionBar?.title = "Détail de la maison"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val imageId = resources.getIdentifier(maison.image, "drawable", packageName)
        val ivDetail = findViewById<ImageView>(R.id.ivDetail)
        if (imageId != 0) {
            ivDetail.setImageResource(imageId)
        } else {
            ivDetail.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        findViewById<TextView>(R.id.tvDetailTitre).text = maison.titre
        findViewById<TextView>(R.id.tvDetailVille).text = maison.ville
        findViewById<TextView>(R.id.tvDetailNote).text = "★ ${maison.note}"
        findViewById<TextView>(R.id.tvDetailInfos).text =
            "${maison.capacite} voyageurs · ${maison.chambres} chambres"
        findViewById<TextView>(R.id.tvDetailDescription).text = maison.description
        findViewById<TextView>(R.id.tvDetailPrix).text = "${maison.prix} DT / nuit"

        findViewById<Button>(R.id.btnReserver).setOnClickListener {
            val intent = Intent(this, ReservationActivity::class.java)
            intent.putExtra("MAISON", maison)
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}