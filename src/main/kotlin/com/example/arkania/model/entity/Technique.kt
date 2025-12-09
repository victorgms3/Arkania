package com.example.arkania.model.entity

import jakarta.persistence.*
import com.example.arkania.model.entity.Element

@Entity
class Technique(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var nom: String,
    @Column(name = "p_technique")
    var precision: Double,
    var multiplicateurDePuissance: Double,
    var estBuff: Boolean,
    var estDebuff: Boolean,
    var faireDegat: Boolean,
    @ManyToOne
    @JoinColumn(name = "element_id")
    var elementTechnique: Element,
    var estSpecial: Boolean

)
