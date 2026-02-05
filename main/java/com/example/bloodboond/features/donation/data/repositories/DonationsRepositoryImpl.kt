package com.example.bloodboond.features.donation.data.repositories

import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class DonationsRepositoryImpl(
    private val api: ApiService   // <-- Cambiado de DonationApi a ApiService
) : DonationsRepository {

    override suspend fun getAllDonations(): List<Donation> {
        return api.getAllDonations().map { dto ->
            dto.toDomain()
        }
    }

    override suspend fun getDonationById(id: Int): Donation? {
        return api.getDonationById(id)?.toDomain()
    }

    override suspend fun createDonation(donation: Donation): Int {
        return api.createDonation(donation.toDto()).donationId
    }

    override suspend fun updateDonation(donation: Donation): Boolean {
        return api.updateDonation(donation.toDto()).success
    }

    override suspend fun deleteDonation(id: Int): Boolean {
        return api.deleteDonation(id).success
    }

    // --- Funciones de mapeo entre DTO y dominio ---
    private fun com.example.bloodboond.features.donation.data.datasources.remote.model.DonationResponse.toDomain(): Donation {
        return Donation(
            id = this.id,
            requestId = this.requestId,
            userId = this.userId,
            estado = this.estado,
            createdAt = this.createdAt,
            donante = this.donante,
            pacienteNombre = this.pacienteNombre,
            tipoSangre = this.tipoSangre
        )
    }

    private fun Donation.toDto(): com.example.bloodboond.features.donation.domain.entities.Donation {
        return this  // Si tu entidad de dominio es igual que el DTO, puedes devolver directamente
    }
}
