package com.example.arkania.controller.adminControllers

import com.example.arkania.model.dao.EspeceMonstreDAO
import com.example.arkania.model.dao.JoueurDAO
import com.example.arkania.model.dao.MonstreDAO
import com.example.arkania.model.dao.TechniqueDAO
import com.example.arkania.model.dao.ZoneDAO
import com.example.arkania.model.entity.Monstre
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class AdminMonstreController(
    private val monstreDAO: MonstreDAO,
    private val especeMonstreDAO: EspeceMonstreDAO,
    private val joueurDAO: JoueurDAO,
    private val techniqueDAO: TechniqueDAO,
    private val zoneDAO: ZoneDAO
) {
    @GetMapping("/admin/monstre")
    fun getMonstrePage(model: Model): String {
        val monstre = monstreDAO.findAll()
        val especeMonstres = especeMonstreDAO.findAll()
        val joueurs = joueurDAO.findAll()
        val techniques = techniqueDAO.findAll()
        val zones = zoneDAO.findAll()
        model.addAttribute(
            "monstres",
            monstre
        )
        model.addAttribute(
            "especeMonstres",
            especeMonstres
        )
        model.addAttribute(
            "joueurs",
            joueurs
        )
        model.addAttribute(
            "techniques",
            techniques)
        model.addAttribute(
            "zones",
            zones)
        return "PageAdmin/monstre"
    }
    // ----- CREATE -----
    @PostMapping("/admin/monstre/create")
    fun createMonstre(
        @RequestParam(required = true) nom: String,
        @RequestParam(required = true) especeId: Int?,
        @RequestParam(required = true) proprietaireId: Int?,
        @RequestParam(required = false) techniqueIds: List<Int>?,
        @RequestParam(required = false) zoneIds: List<Int>?
    ): String {

        val espece = especeId?.let { especeMonstreDAO.findById(it).orElse(null) }
        val proprietaire = proprietaireId?.let { joueurDAO.findById(it).orElse(null) }

        val newMonstre = Monstre(
            id = null,
            nom = nom,
            espece = espece,
            proprietaire = proprietaire
        )

        // Relations ManyToMany (facultatives)
        val techs = techniqueIds?.mapNotNull { techniqueDAO.findById(it).orElse(null) }?.toMutableSet() ?: mutableSetOf()
        val zs = zoneIds?.mapNotNull { zoneDAO.findById(it).orElse(null) }?.toMutableList() ?: mutableListOf()
        newMonstre.techniqueMonstre = techs
        newMonstre.zones = zs

        monstreDAO.save(newMonstre)
        return "redirect:/admin/monstre"
    }

    // ----- UPDATE -----
    @PostMapping("/admin/monstre/{id}/update")
    fun updateMonstre(
        @PathVariable id: Int,
        @RequestParam nom: String,
        @RequestParam especeId: Int?,
        @RequestParam proprietaireId: Int?,
        @RequestParam(required = false) techniqueIds: List<Int>?,
        @RequestParam(required = false) zoneIds: List<Int>?
    ): String {

        val monstre = monstreDAO.findById(id).orElseThrow()

        monstre.nom = nom
        monstre.espece = especeId?.let { especeMonstreDAO.findById(it).orElse(null) }
        monstre.proprietaire = proprietaireId?.let { joueurDAO.findById(it).orElse(null) }

        // Met à jour les relations ManyToMany
        val techs = techniqueIds?.mapNotNull { techniqueDAO.findById(it).orElse(null) }?.toMutableSet() ?: mutableSetOf()
        val zs = zoneIds?.mapNotNull { zoneDAO.findById(it).orElse(null) }?.toMutableList() ?: mutableListOf()
        monstre.techniqueMonstre = techs
        monstre.zones = zs

        monstreDAO.save(monstre)
        return "redirect:/admin/monstre"
    }

    // ----- DELETE -----
    @PostMapping("/admin/monstre/{id}/delete")
    fun deleteMonstre(@PathVariable id: Int): String {
        if (monstreDAO.existsById(id)) {
            monstreDAO.deleteById(id)
        }
        return "redirect:/admin/monstre"
    }
}

