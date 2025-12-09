package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class Combat(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var dateCombat: String,

    @ManyToMany(mappedBy = "combats")
    var joueurs: MutableList<Joueur> = mutableListOf(),

    @OneToOne
    @JoinColumn(name = "attaquant_id")
    var attaquant: Monstre? = null,

    @OneToOne
    @JoinColumn(name = "defenseur_id")
    var defenseur: Monstre? = null

)
