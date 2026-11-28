package com.example.myfirstapp
fun main(){
    val produits = ArrayList<Prouduit>()

    produits.add(
        Prouduit(1, "Ordinateur", 2.5, 500.0)
    )

    produits.add(
        Telephone(2, "Samsung", 0.2, 300.0, 6.5, "Android 14")
    )

    produits.add(
        Telephone(3, "iPhone", 0.18, 900.0, 6.1, "Android 15")
    )

    for (p in produits) {
        p.afficher()
        println("----------------")
    }

    val resultat = produits.find {
        it.getPrice() > 100.0
    }

    println("Produit dont le prix est supérieur à 100 :")

    resultat?.afficher()
}