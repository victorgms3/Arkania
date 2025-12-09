package com.example.arkania.controller

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@Controller
class ZoneController {

    @GetMapping("/map")
    fun map(): String {
        return "map"
    }

    @GetMapping("/zone/{nom}")
    fun zoneDetail(@PathVariable nom: String, model: Model): String {
        model.addAttribute("zone", nom)
        return "zoneDetails"
        TODO("Faire le chemin ")
    }
}
