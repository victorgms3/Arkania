package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class Ligne(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var quantite: Int,
    @ManyToOne
    @JoinColumn(name = "joueur_id")
    var joueur: Joueur? = null,

    @ManyToOne
    @JoinColumn(name = "objet_id")
    var objet: Objet? = null

)
