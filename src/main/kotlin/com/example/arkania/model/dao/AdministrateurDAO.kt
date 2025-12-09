package com.example.arkania.model.dao

import com.example.arkania.model.entity.Administrateur
import org.springframework.data.jpa.repository.JpaRepository

interface AdministrateurDAO : JpaRepository<Administrateur, Int>
