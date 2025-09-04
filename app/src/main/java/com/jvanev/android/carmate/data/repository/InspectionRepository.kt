package com.jvanev.android.carmate.data.repository

import androidx.compose.ui.graphics.ImageBitmap
import com.jvanev.android.carmate.data.model.InspectionCheckResult

interface InspectionRepository {
    suspend fun getCaptchaImage(): ImageBitmap

    suspend fun checkInspection(licensePlate: String, captcha: String): InspectionCheckResult
}
