package com.example.arkania.controller.adminControllers

import com.example.arkania.model.dao.ObjetDAO
import com.example.arkania.model.entity.Objet
import com.example.arkania.model.entity.MonsterKube
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
class AdminObjetController(private val objetDAO: ObjetDAO) {

    // Liste des objets (READ)
    @GetMapping("/admin/objets")
    fun index(model: Model): String {
        val objets = objetDAO.findAll()
        model.addAttribute("objets", objets)
        return "PageAdmin/objets"
    }

    // Mise à jour simple Nom/Description (UPDATE)
    @PostMapping("/admin/objets/{id}/update")
    fun updateObjet(
        @PathVariable id: Int,
        @RequestParam nom: String,
        @RequestParam description: String,
    ): String {
        val opt = objetDAO.findById(id).orElseThrow()
        opt.nom = nom
        opt.description = description
        objetDAO.save(opt )

        return "redirect:/admin/objets"
    }

    // Suppression (DELETE)
    @PostMapping("/admin/objets/{id}/delete")
    fun deleteObjet(@PathVariable id: Int): String {
        if (objetDAO.existsById(id)) {
            objetDAO.deleteById(id)
        }
        return "redirect:/admin/objets"
    }

    //Creation (Create)
    @PostMapping("/admin/objets/create")
    fun createObjet(
        @RequestParam nom: String,
        @RequestParam description: String
    ): String {
        
        val newObject: Objet = MonsterKube(
            null,
            nom,
            description,
            0.5
        )

        objetDAO.save(newObject)

        return "redirect:/admin/objets"
    }

}