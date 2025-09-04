package com.jvanev.android.carmate.data.source.network.response

import androidx.annotation.Keep

@Keep
data class InspectionCheckFailureResponse(val validation: InspectionCheckValidationResponse) {
    @Keep
    data class InspectionCheckValidationResponse(
        val regNumValid: Boolean,
        val captchaValid: Boolean,
        val stickerNumValid: Boolean,
    )
}
