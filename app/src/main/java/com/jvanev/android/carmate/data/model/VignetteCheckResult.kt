package com.jvanev.android.carmate.data.model

import com.jvanev.android.carmate.data.source.network.response.VignetteCheckResponse

sealed class VignetteCheckResult {
    data class Success(
        val id: String,
        val status: String,
        val validFrom: String,
        val validTo: String,
        val issuedAt: String,
        val licensePlate: String,
        val vehicleClass: String,
        val emissionsClass: String,
        val price: Double,
        val currency: String,
    ) : VignetteCheckResult()

    data object Failure : VignetteCheckResult()

    data object Undefined : VignetteCheckResult()
}

fun VignetteCheckResponse.VignetteResponse.toSuccess(): VignetteCheckResult.Success {
    return VignetteCheckResult.Success(
        id = vignetteNumber,
        status = status,
        validFrom = validityDateFromFormated,
        validTo = validityDateToFormated,
        issuedAt = issueDateFormated,
        licensePlate = licensePlateNumber,
        vehicleClass = vehicleClass,
        emissionsClass = regex.findAll(emissionsClass).map { it.value }.joinToString(),
        price = price,
        currency = currency,
    )
}

/**
 * This regular expression matches strings like Евро 0, Евро 1, Евро 2.
 */
private val regex = Regex("[А-Яа-яA-Za-z]+\\s+\\d+")
