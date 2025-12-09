package com.example.arkania.model.dao

import com.example.arkania.model.entity.PalierTechnique
import org.springframework.data.jpa.repository.JpaRepository

interface PalierTechniqueDAO : JpaRepository<PalierTechnique, Int> {
}