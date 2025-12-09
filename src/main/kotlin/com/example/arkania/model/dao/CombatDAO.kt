package com.example.arkania.model.dao

import com.example.arkania.model.entity.Combat
import org.springframework.data.jpa.repository.JpaRepository

interface CombatDAO : JpaRepository<Combat, Int>