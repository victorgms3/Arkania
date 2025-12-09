package com.example.arkania.model.dao

import com.example.arkania.model.entity.Joueur
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface JoueurDAO : JpaRepository<Joueur, Int> {
    @Query("select u from Joueur u where u.email = ?1")
    fun findByEmail(email: String): Joueur

    // Vérifie si un utilisateur existe déjà avec cet email
    fun existsByEmail(email: String): Boolean

}
