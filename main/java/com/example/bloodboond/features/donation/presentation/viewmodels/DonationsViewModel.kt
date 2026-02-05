package com.example.bloodboond.features.donation.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.DeleteDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationByIdUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationsUseCase
import com.example.bloodboond.features.donation.domain.usecases.UpdateDonationUseCase
import com.example.bloodboond.features.donation.presentation.screens.DonationsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DonationsViewModel(
    private val getDonationsUseCase: GetDonationsUseCase,
    private val getDonationByIdUseCase: GetDonationByIdUseCase,
    private val createDonationUseCase: CreateDonationUseCase,
    private val updateDonationUseCase: UpdateDonationUseCase,
    private val deleteDonationUseCase: DeleteDonationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DonationsUiState())
    val uiState = _uiState.asStateFlow()

    /** Cargar todas las donaciones */
    fun loadAllDonations() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = getDonationsUseCase() // Result<List<Donation>>
                result.fold(
                    onSuccess = { donations ->
                        _uiState.update { it.copy(isLoading = false, donations = donations, error = null) }
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /** Cargar una donación por ID */
    fun loadDonationById(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = getDonationByIdUseCase(id) // Result<Donation>
                result.fold(
                    onSuccess = { donation ->
                        _uiState.update { it.copy(isLoading = false, selectedDonation = donation, error = null) }
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /** Crear una nueva donación */
    fun createDonation(donation: Donation) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = createDonationUseCase(donation) // Result<Int> (id generado)
                result.fold(
                    onSuccess = {
                        loadAllDonations() // Recargar lista
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /** Actualizar una donación existente */
    fun updateDonation(donation: Donation) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = updateDonationUseCase(donation) // Result<Boolean>
                result.fold(
                    onSuccess = {
                        loadAllDonations() // Recargar lista
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /** Eliminar una donación */
    fun deleteDonation(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = deleteDonationUseCase(id) // Result<Boolean>
                result.fold(
                    onSuccess = {
                        loadAllDonations() // Recargar lista
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
