package com.example.arkania.model.dao

import com.example.arkania.model.entity.Technique
import org.springframework.data.jpa.repository.JpaRepository

interface TechniqueDAO : JpaRepository<Technique, Int>