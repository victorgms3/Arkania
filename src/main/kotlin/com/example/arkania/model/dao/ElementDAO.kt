package com.example.arkania.model.dao

import com.example.arkania.model.entity.Element
import org.springframework.data.jpa.repository.JpaRepository

interface ElementDAO: JpaRepository<Element, Int>