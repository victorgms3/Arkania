package com.example.arkania.model.service

import com.example.arkania.model.dao.AvisDAO
import com.example.arkania.model.entity.Avis
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Service
class AvisService(
    private val avisRepository: AvisDAO
) {
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    fun getAll(): List<Avis> = avisRepository.findAll()

    fun getById(id: Int): Avis =
        avisRepository.findById(id).orElseThrow { RuntimeException("Avis non trouvé") }

    fun create(titre: String, contenu: String): Avis {
        val avis = Avis(
            titre = titre,
            contenu = contenu,
            datePublication = LocalDateTime.now().format(formatter),
            joueur = null                     // tu pourras mettre le joueur connecté plus tard
        )
        return avisRepository.save(avis)
    }

    fun update(id: Int, titre: String, contenu: String): Avis {
        val existing = getById(id)
        existing.titre = titre
        existing.contenu = contenu
        return avisRepository.save(existing)
    }

    fun delete(id: Int) = avisRepository.deleteById(id)
}