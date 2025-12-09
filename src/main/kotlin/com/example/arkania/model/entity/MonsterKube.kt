package com.example.arkania.model.entity

import jakarta.persistence.Column
import jakarta.persistence.DiscriminatorValue
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
@DiscriminatorValue("Kube")
class MonsterKube (
    id: Int? = null,
    nom: String,
    description: String,
    var chanceCapture: Double
) : Objet(id, nom, description)  {

    override fun utiliser(cible: Monstre): Boolean {
        TODO("Not yet implemented")
    }
}