package com.jvanev.android.carmate.data.repository

import com.jvanev.android.carmate.data.model.FineCheckResult
import com.jvanev.android.carmate.data.model.FineCheckType

interface FineRepository {
    suspend fun checkFines(checkType: FineCheckType, pin: String, value: String): FineCheckResult
}
