package com.jvanev.android.carmate.data.model

sealed class InsuranceCheckResult {
    data class Success(
        val licensePlate: String,
        val insuranceCompany: String,
        val validFrom: String,
        val validTo: String,
    ) : InsuranceCheckResult()

    data class Failure(val message: String) : InsuranceCheckResult()

    data object Undefined : InsuranceCheckResult()
}
