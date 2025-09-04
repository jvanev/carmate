package com.jvanev.android.carmate.data.source.network.service

import com.jvanev.android.carmate.data.source.network.response.VignetteCheckResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface BgTollService {
    @GET("{country_code}/{license_plate}")
    suspend fun checkVignette(
        @Path("country_code") countryCode: String,
        @Path("license_plate") licensePlate: String,
    ): VignetteCheckResponse
}
