package com.jvanev.android.carmate.data.repository

import com.jvanev.android.carmate.data.model.VignetteCheckResult

interface VignetteRepository {
    suspend fun checkVignette(licensePlate: String, countryCode: String = "BG"): VignetteCheckResult
}
