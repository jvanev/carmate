package com.jvanev.android.carmate.data.source.network.request

import androidx.annotation.Keep

@Keep
data class InspectionCheckRequest(val regNum: String, val captcha: String)
