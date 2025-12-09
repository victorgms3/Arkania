package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class Zone(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var nom: String,
    var expZone: Int,
    @ManyToMany
    @JoinTable(
        name = "zone_monstre",
        joinColumns = [JoinColumn(name = "zone_id")],
        inverseJoinColumns = [JoinColumn(name = "monstre_id")]
    )
    var monstres: MutableList<Monstre> = mutableListOf(),
    @OneToOne
    var zoneSuivante: Zone? = null,
    @OneToOne
    var zonePrecedente: Zone? = null,



)
