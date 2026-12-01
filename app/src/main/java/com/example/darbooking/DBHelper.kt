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
}