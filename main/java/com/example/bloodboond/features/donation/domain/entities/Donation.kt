package com.example.bloodboond.features.donation.domain.entities

data class Donation(
    val id: Int,
    val requestId: Int,
    val userId: Int,
    val estado: String,
    val createdAt: String,
    val donante: String,
    val pacienteNombre: String,
    val tipoSangre: String
)