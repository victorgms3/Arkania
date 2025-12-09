package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class Monstre(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var nom: String,
    @ManyToOne
    @JoinColumn(name = "espece_id")
    var espece: EspeceMonstre? = null,
    @ManyToOne
    @JoinColumn(name = "joueur_id")
    var proprietaire: Joueur? = null,
    expInit: Double=0.0,

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "monstre_technique",
        joinColumns = [JoinColumn(name = "monstre_id")],
        inverseJoinColumns = [JoinColumn(name = "technique_id")]
    )
    var techniqueMonstre: MutableSet<Technique> = mutableSetOf(),

    @ManyToMany(mappedBy = "monstres")
    var zones: MutableList<Zone> = mutableListOf<Zone>(),


    @OneToOne(mappedBy = "attaquant")
    var combatAttaque: Combat? = null,

    @OneToOne(mappedBy = "defenseur")
    var combatDefense: Combat? = null,

    )
