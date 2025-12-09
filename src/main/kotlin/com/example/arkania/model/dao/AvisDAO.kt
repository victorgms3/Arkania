package com.example.arkania.model.dao

import com.example.arkania.model.entity.Avis
import org.springframework.data.jpa.repository.JpaRepository

interface AvisDAO : JpaRepository<Avis, Int>