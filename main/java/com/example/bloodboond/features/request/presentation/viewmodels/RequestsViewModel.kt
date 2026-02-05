package com.example.bloodboond.features.request.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.usecases.CreateRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.DeleteRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestByIdUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestsUseCase
import com.example.bloodboond.features.request.domain.usecases.UpdateRequestUseCase
import com.example.bloodboond.features.request.presentation.screens.RequestsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RequestsViewModel(
    private val getRequestsUseCase: GetRequestsUseCase,
    private val getRequestByIdUseCase: GetRequestByIdUseCase,
    private val createRequestUseCase: CreateRequestUseCase,
    private val updateRequestUseCase: UpdateRequestUseCase,
    private val deleteRequestUseCase: DeleteRequestUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RequestsUiState())
    val uiState = _uiState.asStateFlow()

    /** Cargar todas las solicitudes */
    fun loadAllRequests() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = getRequestsUseCase() // Result<List<Request>>
                result.fold(
                    onSuccess = { requests ->
                        _uiState.update { it.copy(isLoading = false, requests = requests, error = null) }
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

    /** Cargar solicitud por ID */
    fun loadRequestById(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = getRequestByIdUseCase(id) // Result<Request>
                result.fold(
                    onSuccess = { request ->
                        _uiState.update { it.copy(isLoading = false, selectedRequest = request, error = null) }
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

    /** Crear nueva solicitud */
    fun createRequest(request: Request) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = createRequestUseCase(request) // Result<Int> (id generado)
                result.fold(
                    onSuccess = {
                        loadAllRequests()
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

    /** Actualizar solicitud existente */
    fun updateRequest(request: Request) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = updateRequestUseCase(request) // Result<Boolean>
                result.fold(
                    onSuccess = {
                        loadAllRequests()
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

    /** Eliminar solicitud */
    fun deleteRequest(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = deleteRequestUseCase(id) // Result<Boolean>
                result.fold(
                    onSuccess = {
                        loadAllRequests()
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
