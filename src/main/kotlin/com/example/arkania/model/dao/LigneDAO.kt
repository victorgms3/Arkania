package com.example.arkania.model.dao


import com.example.arkania.model.entity.Ligne
import org.springframework.data.jpa.repository.JpaRepository

interface LigneDAO : JpaRepository<Ligne, Int>