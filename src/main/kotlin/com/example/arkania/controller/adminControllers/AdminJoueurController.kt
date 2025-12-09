package com.example.arkania.controller.adminControllers

import com.example.arkania.model.dao.JoueurDAO
import com.example.arkania.model.entity.Administrateur
import com.example.arkania.model.entity.Joueur
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDateTime

@Controller
class AdminJoueurController(
    private val joueurDAO: JoueurDAO,
    private val passwordEncoder: PasswordEncoder,
) {
    // READ - Liste des joueurs
    @GetMapping("/admin/joueur")
    fun index(model: Model): String {
        val joueurs = joueurDAO.findAll()
        model.addAttribute("joueur", joueurs)
        return "PageAdmin/joueur"
    }

    // CREATE - Ajout d'un joueur
    @PostMapping("/admin/joueur/create")
    fun createJoueur(
        @RequestParam nom: String,
        @RequestParam prenom: String,
        @RequestParam pseudo: String,
        @RequestParam email: String,
        @RequestParam motDePasseHash: String,
        @RequestParam role: String
    ): String {

        val psw = passwordEncoder.encode(motDePasseHash)

        val newUser = when (role) {
            "ADMIN" -> Administrateur(
                nom = nom,
                prenom = prenom,
                pseudo = pseudo,
                email = email,
                motDePasseHash = passwordEncoder.encode(motDePasseHash),
                dateCreation = LocalDateTime.now()
            )

            else -> Joueur(
                nom = nom,
                prenom = prenom,
                pseudo = pseudo,
                email = email,
                motDePasseHash = passwordEncoder.encode(motDePasseHash),
                dateCreation = LocalDateTime.now()
            )
        }

        joueurDAO.save(newUser)

        return "redirect:/admin/joueur"
    }

    // UPDATE - Mise à jour des infos principales
    @PostMapping("/admin/joueur/{id}/update")
    fun updateJoueur(
        @PathVariable id: Int,
        @RequestParam nom: String,
        @RequestParam prenom: String,
        @RequestParam pseudo: String,
        @RequestParam email: String
    ): String {

        val joueur = joueurDAO.findById(id).orElseThrow()

        joueur.nom = nom
        joueur.prenom = prenom
        joueur.pseudo = pseudo
        joueur.email = email

        joueurDAO.save(joueur)

        return "redirect:/admin/joueur"
    }

    // DELETE - Suppression d'un joueur
    @PostMapping("/admin/joueur/{id}/delete")
    fun deleteJoueur(@PathVariable id: Int): String {

        if (joueurDAO.existsById(id)) {
            joueurDAO.deleteById(id)
        }

        return "redirect:/admin/joueur"
    }
}
