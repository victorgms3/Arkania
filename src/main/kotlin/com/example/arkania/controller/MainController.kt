package com.example.arkania.controller

import com.example.arkania.model.dao.JoueurDAO
import com.example.arkania.model.entity.Avis
import com.example.arkania.model.service.AvisService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.security.core.Authentication
import org.springframework.security.authentication.AnonymousAuthenticationToken
import org.springframework.web.bind.annotation.PathVariable

@Controller
class MainController(
    private val joueurDAO: JoueurDAO,
    private val avisService: AvisService
) {


    /**
     * Méthode permettant d'afficher la page d'accueil de l'application.
     * @return le chemin vers le template a partir du dossier ressources/templates (on ne marque pas le .html)
     */
    @GetMapping("/accueil")
    fun home(): String {
        return "index"
    }

    @GetMapping("/instruction")
    open fun instruction(): String {
        return "instruction"
    }

    @GetMapping("/easterEgg")
    fun easterEgg(): String {
        return "easterEgg"
    }

    @GetMapping("/jeu")
    open fun jeu(authentication: Authentication?): String {
        // Redirige automatiquement vers la page de login si l'utilisateur n'est pas connecté
        if (authentication == null || !authentication.isAuthenticated || authentication is AnonymousAuthenticationToken) {
            return "redirect:/arkania/login"
        }
        return "jeu"
    }

//    @GetMapping("/avis")
//    open fun avis(): String {
//        return "avis"
//    }

    @GetMapping("/admin")
    open fun admin(): String {
        return "PageAdmin/index"
    }

    @GetMapping("/arkania/login")
    fun login(
        @RequestParam error: Boolean?,
        @RequestParam(required = false) registered: Boolean?,
        model: org.springframework.ui.Model
    ): String {
        // Ajoute un attribut "error" au modèle si la requête contient une erreur
        model.addAttribute("error", error == true)
        // Affiche un message de succès après inscription
        model.addAttribute("registered", registered == true)
        return "login"
    }

    @GetMapping("/arkania/profil")
    fun profile(authentication: org.springframework.security.core.Authentication, model: Model): String {
        // Récupération des rôles (authorities) de l'utilisateur connecté
        val roles = authentication.authorities.map { it.authority }

        // Si l'utilisateur est admin → redirection vers la page admin
        if ("ROLE_ADMIN" in roles) {
            return "PageAdmin/index"
        }

        // Sinon → on affiche la page profile joueur
        // Récupère le joueur connecté via son email (username)
        val email = authentication.name
        val joueur = joueurDAO.findByEmail(email)
        model.addAttribute("joueur", joueur)
        return "playerAccount"
    }

    @GetMapping("/joueur")
    open fun joueur(): String {
        return "PageAdmin/joueur"
    }

    //Test pour register :
    data class RegisterForm(
        var nom: String? = null,
        var prenom: String? = null,
        var pseudo: String? = null,
        var email: String? = null,
        var password: String? = null,
        var confirmPassword: String? = null
    )

    @GetMapping("/arkania/register")
    fun showRegister(model: Model): String {
        model.addAttribute("form", RegisterForm())
        return "register"
    }

    @PostMapping("/arkania/register")
    fun handleRegister(@ModelAttribute("form") form: RegisterForm): String {
        // traitement (validation, sauvegarde, etc.)
        return "redirect:/arkania/login"
    }


}