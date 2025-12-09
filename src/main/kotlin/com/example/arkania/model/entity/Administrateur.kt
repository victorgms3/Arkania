package com.example.arkania.model.entity
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@DiscriminatorValue("ADMIN")
class Administrateur(
    id: Int? = null,
    nom: String,
    prenom: String,
    pseudo: String,
    email: String,
    motDePasseHash: String,
    dateCreation: LocalDateTime?,

    @ElementCollection
    var privileges: List<String>? = listOf()
) : Joueur(id, nom , prenom , pseudo , email, motDePasseHash , dateCreation ) {
}
