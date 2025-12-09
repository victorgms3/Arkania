package com.example.arkania.model.entity
import jakarta.persistence.*

@Entity
class Element(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Int? = null,
    var nom: String
)
