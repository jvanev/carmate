package com.jvanev.android.carmate.data.model

import androidx.annotation.StringRes
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.data.source.network.response.FineCheckResponse

sealed class FineCheckResult {
    data class Success(val hasFines: Boolean, val fineGroups: List<FineGroup>) : FineCheckResult()

    data object Failure : FineCheckResult()

    data object Undefined : FineCheckResult()
}

data class FineGroup(@param:StringRes val groupName: Int, val fines: List<Fine>)

data class Fine(
    val documentNumber: String,
    val issueDate: String,
    val amount: String,
    val discount: String,
    val vehicleNumber: String?,
    val breachOfOrder: String,
    val breachDate: String?,
)

fun FineCheckResponse.toSuccess(): FineCheckResult.Success {
    val fineGroups = obligationsData.map { group ->
        FineGroup(
            groupName = if (group.unitGroup == 1) {
                R.string.fine_group_traffic_police
            } else {
                R.string.fine_group_personal_documents
            },
            fines = group.obligations.map { obligation ->
                val additionalData = obligation.additionalData
                val number = "${additionalData.documentSeries} ${additionalData.documentNumber}"

                Fine(
                    documentNumber = number,
                    issueDate = additionalData.issueDate.split("-").reversed().joinToString("."),
                    amount = obligation.amount,
                    discount = obligation.discountAmount,
                    vehicleNumber = additionalData.vehicleNumber,
                    breachOfOrder = additionalData.breachOfOrder,
                    breachDate = additionalData.breachDate
                        ?.split("-")
                        ?.reversed()
                        ?.joinToString("."),
                )
            }
        )
    }

    return FineCheckResult.Success(
        hasFines = fineGroups.any { it.fines.isNotEmpty() },
        fineGroups = fineGroups,
    )
}
