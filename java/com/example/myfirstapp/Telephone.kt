package com.example.myfirstapp

class Telephone(
    numero: Int,
    libelle: String,
    poids: Double,
    prix: Double,
    val tailleEcran: Double,
    val osVersion: String
) : Prouduit(numero, libelle,poids ,prix){
    override fun afficher() {
        super.afficher()
        println("Taille écran : $tailleEcran")
        println("OS Version : $osVersion")
    }

    fun estNouveau(): Boolean {
        val version = osVersion
            .substringAfter("Android ", "")
            .split(".")[0]
            .toIntOrNull() ?: 0

        return version >= 14
    }
}