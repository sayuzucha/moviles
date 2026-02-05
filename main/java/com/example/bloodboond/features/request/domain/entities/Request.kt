package com.example.bloodboond.features.request.domain.entities

data class Request(
    val id: Int,
    val pacienteNombre: String,
    val tipoSangre: String,
    val hospitalUbicacion: String,
    val unidadesRequeridas: Int,
    val estado: String,
    val creadoPor: Int
)