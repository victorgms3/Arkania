package com.example.arkania.controller

import com.example.arkania.model.service.AvisService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
class AvisViewController(
    private val avisService: AvisService
) {

    @GetMapping("/avis")
    fun showAvisPage(model: Model): String {
        model.addAttribute("avisList", avisService.getAll())
        return "avis"
    }

    @PostMapping("/avis")
    fun addAvis(
        @RequestParam titre: String,
        @RequestParam contenu: String
    ): String {
        avisService.create(titre, contenu)
        return "redirect:/avis"
    }

    @PostMapping("/avis/delete/{id}")
    fun deleteAvis(@PathVariable id: Int): String {
        avisService.delete(id)
        return "redirect:/avis"
    }
}