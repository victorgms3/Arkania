package com.example.arkania.model.dao

import com.example.arkania.model.entity.Monstre
import org.springframework.data.jpa.repository.JpaRepository

interface MonstreDAO : JpaRepository<Monstre, Int> {
}