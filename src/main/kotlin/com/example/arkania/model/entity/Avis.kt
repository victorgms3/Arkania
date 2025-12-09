package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
data class Avis(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var titre: String,
    var contenu: String,
    var datePublication: String,

    @ManyToOne
    @JoinColumn(name = "joueur_id")
    var joueur: Joueur? = null

)
