package com.jvanev.android.carmate.data.repository.impl

import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.google.gson.Gson
import com.jvanev.android.carmate.data.model.InspectionCheckResult
import com.jvanev.android.carmate.data.model.toFailure
import com.jvanev.android.carmate.data.model.toSuccess
import com.jvanev.android.carmate.data.repository.InspectionRepository
import com.jvanev.android.carmate.data.source.network.response.InspectionCheckFailureResponse
import com.jvanev.android.carmate.data.source.network.response.InspectionCheckSuccessResponse
import com.jvanev.android.carmate.data.source.network.service.RTAService
import retrofit2.HttpException
import javax.inject.Inject

class InspectionRepositoryImpl @Inject constructor(
    private val rtaService: RTAService,
) : InspectionRepository {
    override suspend fun getCaptchaImage(): ImageBitmap {
        val bytes = rtaService.fetchCaptchaImage().body()?.bytes()

        return BitmapFactory.decodeByteArray(bytes, 0, bytes!!.size).asImageBitmap()
    }

    override suspend fun checkInspection(
        licensePlate: String,
        captcha: String,
    ): InspectionCheckResult {
        val response = rtaService.checkInspection(licensePlate, captcha)
        val body = response.body()
            ?.string() ?: throw Exception("Remote endpoint returned an empty body")
        val gson = Gson()

        if (!response.isSuccessful) {
            throw HttpException(response)
        }

        // The remote API consistently returns HTTP 200 - regardless of the actual outcome.
        // Since HTTP status codes are meaningless here,
        // success or failure is determined by whether Gson explodes during model deserialization.
        return try {
            gson.fromJson(body, InspectionCheckSuccessResponse::class.java).toSuccess()
        } catch (_: Exception) {
            try {
                gson.fromJson(body, InspectionCheckFailureResponse::class.java).toFailure()
            } catch (_: Exception) {
                InspectionCheckResult.Undefined
            }
        }
    }
}
