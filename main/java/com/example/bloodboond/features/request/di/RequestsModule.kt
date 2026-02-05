package com.example.bloodboond.features.request.di

import com.example.bloodboond.core.di.AppContainer
import com.example.bloodboond.features.request.domain.usecases.CreateRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.DeleteRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestByIdUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestsUseCase
import com.example.bloodboond.features.request.domain.usecases.UpdateRequestUseCase
import com.example.bloodboond.features.request.presentation.viewmodels.RequestsViewModelFactory

class RequestsModule(
    private val appContainer: AppContainer
) {

    private fun provideGetRequestsUseCase() = GetRequestsUseCase(appContainer.requestsRepository)
    private fun provideGetRequestByIdUseCase() =
        GetRequestByIdUseCase(appContainer.requestsRepository)
    private fun provideCreateRequestUseCase() =
        CreateRequestUseCase(appContainer.requestsRepository)
    private fun provideUpdateRequestUseCase() =
        UpdateRequestUseCase(appContainer.requestsRepository)
    private fun provideDeleteRequestUseCase() =
        DeleteRequestUseCase(appContainer.requestsRepository)

    fun provideRequestsViewModelFactory(): RequestsViewModelFactory {
        return RequestsViewModelFactory(
            getRequestsUseCase = provideGetRequestsUseCase(),
            getRequestByIdUseCase = provideGetRequestByIdUseCase(),
            createRequestUseCase = provideCreateRequestUseCase(),
            updateRequestUseCase = provideUpdateRequestUseCase(),
            deleteRequestUseCase = provideDeleteRequestUseCase()
        )
    }
}