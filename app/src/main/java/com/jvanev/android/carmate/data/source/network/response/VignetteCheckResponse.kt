package com.jvanev.android.carmate.data.source.network.response

import androidx.annotation.Keep

@Keep
data class VignetteCheckResponse(val ok: Boolean, val vignette: VignetteResponse?) {
    @Keep
    data class VignetteResponse(
        val licensePlateNumber: String,
        val vignetteNumber: String,
        val vehicleClass: String,
        val emissionsClass: String,
        val validityDateFromFormated: String,
        val validityDateToFormated: String,
        val issueDateFormated: String,
        val price: Double,
        val currency: String,
        val status: String,
    )
}
