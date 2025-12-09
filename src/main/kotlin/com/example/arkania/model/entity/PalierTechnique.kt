package com.example.arkania.model.entity

import jakarta.persistence.*

@Entity
class PalierTechnique(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,
    var niveauRequis : Int,

    @ManyToOne
    @JoinColumn(name = "technique_id")
    var technique: Technique? = null,

    @ManyToOne
    @JoinColumn(name = "espece_id")
    var espece: EspeceMonstre? = null


)