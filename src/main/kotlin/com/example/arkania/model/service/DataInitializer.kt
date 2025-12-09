package com.example.arkania.model.service

import com.example.arkania.model.dao.ElementDAO
import com.example.arkania.model.dao.EspeceMonstreDAO
import com.example.arkania.model.dao.JoueurDAO
import com.example.arkania.model.dao.MonstreDAO
import com.example.arkania.model.dao.ObjetDAO
import com.example.arkania.model.dao.PalierTechniqueDAO
import com.example.arkania.model.dao.TechniqueDAO
import com.example.arkania.model.dao.ZoneDAO
import com.example.arkania.model.entity.Administrateur
import com.example.arkania.model.entity.Technique
import com.example.arkania.model.entity.EspeceMonstre
import com.example.arkania.model.entity.Element
import com.example.arkania.model.entity.Joueur
import com.example.arkania.model.entity.MonsterKube
import com.example.arkania.model.entity.Monstre
import com.example.arkania.model.entity.PalierTechnique
import com.example.arkania.model.entity.Zone
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.String

@Component
class DataInitializer(
     val TechniqueDAO: TechniqueDAO,
     val EspeceMonstreDAO: EspeceMonstreDAO,
     val MonstreDAO: MonstreDAO,
     val ZoneDAO: ZoneDAO,
     val ObjetDAO: ObjetDAO,
     val PalierTechniqueDAO: PalierTechniqueDAO,
     val ElementDAO: ElementDAO,
     val joueurDAO: JoueurDAO,
     val passwordEncoder: PasswordEncoder
) : CommandLineRunner {

    override fun run(vararg args: String?) {
        // Vérifie si la base contient déjà des données
        if (TechniqueDAO.count() > 0 ||
            EspeceMonstreDAO.count() > 0 ||
            ZoneDAO.count() > 0 ||
            ObjetDAO.count() > 0 ||
            ElementDAO.count() > 0 ||
            MonstreDAO.count() > 0 ||
            PalierTechniqueDAO.count() > 0 ||
            joueurDAO.count() > 0) {
            println("ℹ️ Données déjà présentes, initialisation ignorée.")
            return
        }
        println("🚀 Initialisation des données...")






        // === Joueur / Entraineur / Propriétaire ===
//        val joueur = Joueur(null,
//            "Nolan",
//            "rien",
//            "123",null,
//            )
//        val joueur2 = Joueur(null,
//            "Victor",
//            "rien",
//            "123",null,
//        )
//
//        joueurDAO.saveAll(listOf(admin,joueur2))

        println("🚀Joueur")


        // === Element ===
        val feu = Element(nom = "Feu")
        val plante = Element(nom = "Plante")
        val eau = Element(nom = "Eau")
        val insecte = Element(nom = "Insecte")
        val roche = Element(nom = "Roche")
        val normal = Element(nom = "Normal")

        println("🚀ELEMENT")
        // === Sauvegarde des Elements ===
        ElementDAO.saveAll(listOf(
            feu,
            plante,
            eau,
            insecte,
            roche,
            normal)
        )

        // === EspèceMonstre ===
        val EspeceSpringleaf = EspeceMonstre(
            null,
            "Springleaf",
            "Graine",
            9,
            11,
            10,
            12,
            14,
            60,
            6.5,
            9.0,
            8.0,
            7.0,
            10.0,
            34.0,
            "Petit monstre espiègle rond comme une graine, adore le soleil.",
            "Sa feuille sur la tête indique son humeur.",
            "Curieux, amical, timide",
            elements = mutableListOf(plante)
        )
        val EspeceFlamkip = EspeceMonstre(
            null,
            "Flamkip",
            "Animal",
            50,
            12,
            8,
            13,
            16,
            7,
            22.0,
            10.0,
            5.5,
            9.5,
            9.5,
            6.5,
            "Petit animal entouré de flammes, déteste le froid.",
            "Sa flamme change d’intensité selon son énergie",
            "Impulsif, joueur, loyal"
        )
        val EspeceAquamy = EspeceMonstre(
            null,
            "Aquamy",
            "Meteo",
            55,
            10,
            11,
            9,
            14,
            14,
            27.0,
            9.0,
            10.0,
            7.5,
            12.0,
            12.0,
            "Créature vaporeuse semblable à un nuage, produit des gouttes pures.",
            "Fait baisser la température en s’endormant.",
            "Calme, rêveur, mystérieux",
            elements = mutableListOf(eau)
        )

        println("🚀Especes")
        // === Sauvegarde des Especes ===
        EspeceMonstreDAO.saveAll(listOf(
            EspeceSpringleaf,
            EspeceFlamkip,
            EspeceAquamy)
        )

        // === Technique ===

        val flammeche = Technique(
            null,
            "Flammèche",
            90.0,
            1.2,
            false,
            false,
            true,
            feu,
            true
        )
        val charge = Technique(null,
            "Charge",
            95.0,
            1.0,
            false,
            false,
            true,
            normal,
            false
        )

        println("🚀Techniques")
        // === Sauvegarde des Techniques ===
        TechniqueDAO.saveAll(
            listOf(
                flammeche,
                charge
            )
        )

        // === Individu/Monstre ===
        val springleaf = Monstre(null,
            "springleaf",
            EspeceSpringleaf,
            null,
            1500.0
        )
        val flamkip = Monstre(
            null,
            "flamkip",
            EspeceFlamkip,
            null,
            1500.0
        )
        val aquamy = Monstre(
            null,
            "aquamy",
            EspeceAquamy,
            null,
            1500.0
        )

        println("🚀Monstres")
        // === Sauvegarde des Monstres ===
        MonstreDAO.saveAll(listOf(
            springleaf,
            flamkip,
            aquamy)
        )

        // === Insert Admin/Client ===
        val admin = Administrateur(
            id = null,
            nom = "Super",
            prenom = "Admin",
            pseudo = "ROOT",
            email = "admin@admin.com",
            motDePasseHash = passwordEncoder.encode("admin123"), // mot de passe hashé
            LocalDateTime.now(),
            null
        )



        val joueur = Joueur(
            id = null,
            nom = "Jean",
            prenom = "Joueur1",
            pseudo = "Utilisateur",
            email = "joueur",
            motDePasseHash =  passwordEncoder.encode("123"), // mot de passe hashé
            LocalDateTime.now(),
            mutableListOf(aquamy,flamkip),
            null,
            null
        )
        // On enregistre d'abord les comptes
        joueurDAO.saveAll(listOf(admin, joueur))


        aquamy.proprietaire = joueur
        flamkip.proprietaire = joueur
        MonstreDAO.saveAll(listOf(aquamy, flamkip))

        // === Route ===
        var route1 = Zone(null,
            "Route 1",
            0,
            mutableListOf(springleaf,aquamy),
            null,
            null
        )
        var route2 = Zone(null,
            "Route 2",
            800,
            mutableListOf(springleaf,flamkip),
            null,
            null
        )

        println("🚀Zones")
        // === Sauvegarde des Zones ===
        ZoneDAO.saveAll(listOf(route1,route2))



        // === Palier technique ===
        //On a retirer la liste (liste injecter dans la game dans le sprint3
        val palierTest1 = PalierTechnique( niveauRequis = 3, technique = charge)
        val palierTest2 = PalierTechnique( niveauRequis = 6, technique = flammeche)

        println("🚀PaliersTechniques")
        // === Sauvegarde des PaliersTechniques ===
        PalierTechniqueDAO.saveAll(listOf(
            palierTest1,
            palierTest2)
        )

        // === Objet / MonsterKube ===
        var kube1 = MonsterKube(null,
            "Kube",
            "Un petit kube pour capturer un monstre",
            50.0
        )
        var kube2 = MonsterKube(null,
            "Kube2",
            "Un gros kube pour capturer deux monstres",
            50.0)
        println("🚀Objet/MonsterKube")
        // === Sauvegarde des objets ===
        ObjetDAO.saveAll(listOf(kube1,kube2))


        println("✅ Données initiales insérées : " +
                "${EspeceMonstreDAO.count()} " + "Espèces," +
                " ${TechniqueDAO.count()} Techniques." +
                " ${MonstreDAO.count()} Monstres." +
                " ${ZoneDAO.count()} Zones." +
                " ${ObjetDAO.count()} Objets." +
                " ${PalierTechniqueDAO.count()} Paliers." +
                " ${ElementDAO.count()} Elements." +
                " ${joueurDAO.count()} Joueurs."
        )
    }
}