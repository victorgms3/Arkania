package com.example.arkania.model.entity
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_Joueur", discriminatorType = DiscriminatorType.STRING)
open class Joueur(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)

    var id: Int? = null,
    var nom: String,
    var prenom: String,
    var pseudo: String,
    var email: String,
    /**
     * Mot de passe de l'utilisateur.
     * ⚠️ À stocker obligatoirement hashé (BCrypt) !
     */
    var motDePasseHash: String,
    /**
     * Date de création de l’enregistrement.
     * - initialisée automatiquement lors de la création
     * - non modifiable après insertion (updatable = false)
     */
    @Column(nullable = false, updatable = false)
    var dateCreation: LocalDateTime? = LocalDateTime.now(),


    /**
     * Listes de monstres associés au joueur.
     * Les deux collections pointent actuellement vers la même relation (proprietaire côté Monstre).
     * Cela permet de les utiliser pour l'affichage (équipe/boîte) en attendant une
     * différenciation métier ultérieure.
     */
    @OneToMany(mappedBy = "proprietaire")
    var equipeMonstres: MutableList<Monstre>? = mutableListOf(),
//    @OneToMany(mappedBy = "proprietaire")
//    var boiteMonstres: MutableList<Monstre>? = mutableListOf(),

    @ManyToMany
    @JoinTable(
        name = "joueur_combat",
        joinColumns = [JoinColumn(name = "joueur_id")],
        inverseJoinColumns = [JoinColumn(name = "combat_id")]
    )
    var combats: MutableList<Combat>? = mutableListOf(),

    @OneToMany(mappedBy = "joueur")
    var avis: MutableList<Avis>? = mutableListOf()

)