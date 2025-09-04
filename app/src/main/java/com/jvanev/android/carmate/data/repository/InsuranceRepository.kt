package com.jvanev.android.carmate.data.repository

import com.jvanev.android.carmate.data.model.IdentifiableCaptcha
import com.jvanev.android.carmate.data.model.InsuranceCheckResult

interface InsuranceRepository {
    suspend fun getCaptchaImage(): IdentifiableCaptcha

    suspend fun checkInsurance(
        licensePlate: String,
        captchaCode: String,
        captchaId: String,
    ): InsuranceCheckResult
}
