package com.example.bloodboond.core.di
import android.content.Context
import com.example.bloodboond.BuildConfig
import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.features.auth.data.repositories.AuthRepositoryImpl
import com.example.bloodboond.features.auth.domain.repositories.AuthRepository
import com.example.bloodboond.features.donation.data.repositories.DonationsRepositoryImpl
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository
import com.example.bloodboond.features.request.data.repositories.RequestsRepositoryImpl
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }


    // --- Auth ---
    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(apiService)
    }

    // --- Requests ---
    val requestsRepository: RequestsRepository by lazy {
        RequestsRepositoryImpl(apiService)
    }

    // --- Donations ---
    val donationsRepository: DonationsRepository by lazy {
        DonationsRepositoryImpl(apiService)
    }
}