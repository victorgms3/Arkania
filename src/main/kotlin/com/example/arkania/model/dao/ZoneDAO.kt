package com.example.arkania.model.dao


import com.example.arkania.model.entity.Zone
import org.springframework.data.jpa.repository.JpaRepository

interface ZoneDAO : JpaRepository<Zone, Int>