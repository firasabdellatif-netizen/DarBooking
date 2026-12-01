package com.example.darbooking

data class Reservation(
    val id: Int,
    val maisonId: Int,
    val titre: String,
    val ville: String,
    val dateArrivee: String,
    val dateDepart: String,
    val voyageurs: Int,
    val nuits: Int,
    val total: Int,
    val client: String
)