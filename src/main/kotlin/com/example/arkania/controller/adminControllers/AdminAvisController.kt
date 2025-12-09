package com.example.arkania.controller.adminControllers

import com.example.arkania.model.service.AvisService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/avis")
class AdminAvisController(
    private val avisService: AvisService
) {

    @GetMapping
    fun getAll() = avisService.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int) = avisService.getById(id)

    @PostMapping
    fun create(@RequestParam titre: String, @RequestParam contenu: String)
            = avisService.create(titre, contenu)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Int,
        @RequestParam titre: String,
        @RequestParam contenu: String
    ) = avisService.update(id, titre, contenu)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int) = avisService.delete(id)
}
