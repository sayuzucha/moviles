package com.example.bloodboond.features.auth.domain.entities

data class User(
    val id: Int,
    val nombre: String,
    val email: String,
    val tipoSangre: String,
    val telefono: String,
    val token: String? = null
)