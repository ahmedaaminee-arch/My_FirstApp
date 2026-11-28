package com.example.myfirstapp

open class Prouduit(
    val numero: Int,
    val libelle: String,
    val poids: Double,
    val prix: Double
) { open fun afficher() {
    println("Numero : $numero")
    println("Libelle : $libelle")
    println("Poids : $poids")
    println("Prix : $prix")
}

    fun getPrice(): Double {
        return prix
    }


}