package com.jvanev.android.carmate.data.repository.impl

import com.jvanev.android.carmate.data.model.VignetteCheckResult
import com.jvanev.android.carmate.data.model.toSuccess
import com.jvanev.android.carmate.data.repository.VignetteRepository
import com.jvanev.android.carmate.data.source.network.service.BgTollService
import javax.inject.Inject

class VignetteRepositoryImpl @Inject constructor(
    private val bgTollService: BgTollService,
) : VignetteRepository {
    override suspend fun checkVignette(
        licensePlate: String,
        countryCode: String,
    ): VignetteCheckResult {
        val response = bgTollService.checkVignette(countryCode, licensePlate)

        return response.vignette?.toSuccess() ?: VignetteCheckResult.Failure
    }
}
