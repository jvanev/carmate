package com.jvanev.android.carmate.data.repository.impl

import com.jvanev.android.carmate.data.model.FineCheckResult
import com.jvanev.android.carmate.data.model.FineCheckType
import com.jvanev.android.carmate.data.model.toSuccess
import com.jvanev.android.carmate.data.repository.FineRepository
import com.jvanev.android.carmate.data.source.network.service.FineService
import com.jvanev.android.carmate.util.toEnglishLicensePlate
import javax.inject.Inject

class FineRepositoryImpl @Inject constructor(
    private val fineService: FineService,
) : FineRepository {
    override suspend fun checkFines(
        checkType: FineCheckType,
        pin: String,
        value: String,
    ): FineCheckResult {
        val response = when (checkType) {
            FineCheckType.DRIVING_LICENSE -> fineService.checkFines(
                checkType = checkType.value,
                personalIdentificationNumber = pin,
                drivingLicenseNumber = value,
            )

            FineCheckType.PERSONAL_DOCUMENT -> fineService.checkFines(
                checkType = checkType.value,
                personalIdentificationNumber = pin,
                personalDocumentNumber = value,
            )

            FineCheckType.LICENSE_PLATE -> fineService.checkFines(
                checkType = checkType.value,
                personalIdentificationNumber = pin,
                vehicleLicensePlate = value.toEnglishLicensePlate(),
            )
        }

        return if (response.obligationsData.any { it.errorNoDataFound || it.errorReadingData }) {
            FineCheckResult.Failure
        } else {
            response.toSuccess()
        }
    }
}
