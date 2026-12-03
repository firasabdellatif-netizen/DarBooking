package com.example.darbooking

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import org.json.JSONObject

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences("DarBookingPrefs", MODE_PRIVATE)
        val user = prefs.getString("CURRENT_USER", "voyageur")
        findViewById<TextView>(R.id.tvWelcome).text = "Bonjour, $user"

        findViewById<Button>(R.id.btnMesReservations).setOnClickListener {
            startActivity(Intent(this, MesReservationsActivity::class.java))
        }

        findViewById<Button>(R.id.btnProfil).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        val maisons = lireMaisonsDepuisJSON()
        val listView = findViewById<ListView>(R.id.listViewMaisons)
        listView.adapter = MaisonAdapter(this, maisons)

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("MAISON", maisons[position])
            startActivity(intent)
        }
    }

    private fun lireMaisonsDepuisJSON(): List<Maison> {
        val liste = ArrayList<Maison>()
        val jsonString = assets.open("maisons.json").bufferedReader().use { it.readText() }
        val array = JSONObject(jsonString).getJSONArray("maisons")
        for (i in 0 until array.length()) {
            val m = array.getJSONObject(i)
            liste.add(
                Maison(
                    id = m.getInt("id"),
                    titre = m.getString("titre"),
                    ville = m.getString("ville"),
                    prix = m.getInt("prix"),
                    capacite = m.getInt("capacite"),
                    chambres = m.getInt("chambres"),
                    note = m.getDouble("note"),
                    description = m.getString("description"),
                    image = m.getString("image")
                )
            )
        }
        return liste
    }
}