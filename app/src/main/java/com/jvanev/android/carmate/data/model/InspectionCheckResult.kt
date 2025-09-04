package com.jvanev.android.carmate.data.model

import com.jvanev.android.carmate.data.source.network.response.InspectionCheckFailureResponse
import com.jvanev.android.carmate.data.source.network.response.InspectionCheckSuccessResponse

sealed class InspectionCheckResult {
    data class Success(
        val licensePlate: String,
        val vin: String,
        val nextInspectionDate: String,
        val isValid: Boolean,
        val isPeriodic: Boolean,
        val ecoCategory: Int?,
    ) : InspectionCheckResult()

    data class Failure(
        val licensePlateValid: Boolean,
        val captchaValid: Boolean,
        val stickerValid: Boolean,
    ) : InspectionCheckResult()

    data object Undefined : InspectionCheckResult()
}

fun InspectionCheckSuccessResponse.toSuccess(): InspectionCheckResult.Success {
    return InspectionCheckResult.Success(
        licensePlate = rvRegNum,
        vin = rvIdentNum,
        nextInspectionDate = nextInspectionDate,
        isValid = isValid,
        isPeriodic = isPeriodic,
        ecoCategory = ecoCategory,
    )
}

fun InspectionCheckFailureResponse.toFailure(): InspectionCheckResult.Failure {
    return InspectionCheckResult.Failure(
        licensePlateValid = validation.regNumValid,
        captchaValid = validation.captchaValid,
        stickerValid = validation.stickerNumValid,
    )
}
