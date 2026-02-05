package com.example.bloodboond.features.auth.domain.entities

data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,
    val tipoSangre: String,
    val telefono: String
)