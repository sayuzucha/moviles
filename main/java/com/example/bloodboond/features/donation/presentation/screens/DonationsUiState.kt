package com.example.bloodboond.features.donation.presentation.screens

import com.example.bloodboond.features.donation.domain.entities.Donation


data class DonationsUiState(
    val isLoading: Boolean = false,
    val donations: List<Donation> = emptyList(),
    val selectedDonation: Donation? = null,
    val error: String? = null
)