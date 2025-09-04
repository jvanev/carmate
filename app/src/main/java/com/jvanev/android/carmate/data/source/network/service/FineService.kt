package com.jvanev.android.carmate.data.source.network.service

import com.jvanev.android.carmate.data.source.network.response.FineCheckResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FineService {
    @GET("Obligations/AND")
    suspend fun checkFines(
        @Query("additinalDataForObligatedPersonType") checkType: Int,
        @Query("obligedPersonIdent") personalIdentificationNumber: String,
        @Query("drivingLicenceNumber") drivingLicenseNumber: String = "",
        @Query("personalDocumentNumber") personalDocumentNumber: String = "",
        @Query("foreignVehicleNumber") vehicleLicensePlate: String = "",
        @Query("obligatedPersonType") obligatedPersonType: Int = 1,
        @Query("mode") mode: Int = 1,
    ): FineCheckResponse
}
