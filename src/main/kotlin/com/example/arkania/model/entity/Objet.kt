package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_objet", discriminatorType = DiscriminatorType.STRING)

abstract class Objet(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var nom: String,
    var description: String,

){
    abstract fun utiliser(cible: Monstre): Boolean

}
