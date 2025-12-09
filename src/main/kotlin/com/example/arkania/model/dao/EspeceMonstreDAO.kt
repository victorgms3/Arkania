package com.example.arkania.model.dao

import com.example.arkania.model.entity.EspeceMonstre
import org.springframework.data.jpa.repository.JpaRepository

interface EspeceMonstreDAO : JpaRepository<EspeceMonstre, Int>