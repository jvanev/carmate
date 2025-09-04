package com.jvanev.android.carmate.data.model

import androidx.annotation.StringRes

interface NamedItem {
    @get:StringRes
    val nameResource: Int
}
