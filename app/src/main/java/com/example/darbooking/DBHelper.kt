package com.example.darbooking

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "darbooking.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE reservations(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                maison_id INTEGER,
                titre TEXT,
                ville TEXT,
                date_arrivee TEXT,
                date_depart TEXT,
                voyageurs INTEGER,
                nuits INTEGER,
                total INTEGER,
                client TEXT
            )
            """
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS reservations")
        onCreate(db)
    }

    // Lire les réservations d'un client (les plus récentes en premier)
    fun getReservations(client: String): List<Reservation> {
        val liste = ArrayList<Reservation>()
        val cursor = readableDatabase.rawQuery(
            "SELECT id, maison_id, titre, ville, date_arrivee, date_depart, " +
                    "voyageurs, nuits, total, client " +
                    "FROM reservations WHERE client = ? ORDER BY id DESC",
            arrayOf(client)
        )
        cursor.use {
            while (it.moveToNext()) {
                liste.add(
                    Reservation(
                        id = it.getInt(0),
                        maisonId = it.getInt(1),
                        titre = it.getString(2),
                        ville = it.getString(3),
                        dateArrivee = it.getString(4),
                        dateDepart = it.getString(5),
                        voyageurs = it.getInt(6),
                        nuits = it.getInt(7),
                        total = it.getInt(8),
                        client = it.getString(9)
                    )
                )
            }
        }
        return liste
    }

    // Annuler une réservation (DELETE)
    fun annulerReservation(id: Int): Int {
        return writableDatabase.delete("reservations", "id = ?", arrayOf(id.toString()))
    }
}
