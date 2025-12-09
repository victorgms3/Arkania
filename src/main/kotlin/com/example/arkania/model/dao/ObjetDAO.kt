package com.example.arkania.model.dao

import com.example.arkania.model.entity.Objet
import org.springframework.data.jpa.repository.JpaRepository

interface ObjetDAO : JpaRepository<Objet, Int>