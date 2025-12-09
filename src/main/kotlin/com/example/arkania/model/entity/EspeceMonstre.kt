package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class EspeceMonstre(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,

    var nom: String,
    var type: String,
    var baseAttaque: Int,
    var baseDefense: Int,
    var baseVitesse: Int,
    var baseAttaqueSpe: Int,
    var baseDefenseSpe: Int,
    var basePv: Int,
    var modAttaque: Double,
    var modDefense: Double,
    var modVitesse: Double,
    var modAttaqueSpe: Double,
    var modDefenseSpe: Double,
    var modPv: Double,
    var description: String,
    var particularite: String,
    var caracteres: String,

    @ManyToMany
    @JoinTable(
        name = "espece_element",
        joinColumns = [JoinColumn(name = "espece_id")],
        inverseJoinColumns = [JoinColumn(name = "element_id")]
    )
    var elements: MutableList<Element> = mutableListOf(),

    @OneToMany(mappedBy = "espece", cascade = [CascadeType.ALL], orphanRemoval = true)
    var paliersApprentissage: MutableList<PalierTechnique> = mutableListOf()

)
