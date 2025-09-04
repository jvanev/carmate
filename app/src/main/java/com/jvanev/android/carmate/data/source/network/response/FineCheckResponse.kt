package com.jvanev.android.carmate.data.source.network.response

import androidx.annotation.Keep

@Keep
data class FineCheckResponse(val obligationsData: List<FinesGroupResponse>) {
    @Keep
    data class FinesGroupResponse(
        val unitGroup: Int,
        val errorNoDataFound: Boolean,
        val errorReadingData: Boolean,
        val obligations: List<FineResponse>,
    )

    @Keep
    data class FineResponse(
        val amount: String,
        val discountAmount: String,
        val status: String,
        val additionalData: FineDetailsResponse,
    )

    @Keep
    data class FineDetailsResponse(
        val documentSeries: String,
        val documentNumber: String,
        val issueDate: String,
        val vehicleNumber: String?,
        val breachOfOrder: String,
        val breachDate: String?,
    )
}
