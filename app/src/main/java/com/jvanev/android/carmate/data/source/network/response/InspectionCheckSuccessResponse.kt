package com.jvanev.android.carmate.data.source.network.response

import androidx.annotation.Keep

@Keep
data class InspectionCheckSuccessResponse(
    val rvRegNum: String,
    val rvIdentNum: String,
    val nextInspectionDate: String,
    val isValid: Boolean,
    val isPeriodic: Boolean,
    val ecoCategory: Int?,
)
