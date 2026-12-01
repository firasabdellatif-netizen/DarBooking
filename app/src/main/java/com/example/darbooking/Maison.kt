package com.example.darbooking

import java.io.Serializable

data class Maison(
    val id: Int,
    val titre: String,
    val ville: String,
    val prix: Int,
    val capacite: Int,
    val chambres: Int,
    val note: Double,
    val description: String,
    val image: String
) : Serializable