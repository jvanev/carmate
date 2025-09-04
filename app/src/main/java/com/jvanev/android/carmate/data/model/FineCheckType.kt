package com.jvanev.android.carmate.data.model

import com.jvanev.android.carmate.R

enum class FineCheckType(val value: Int, override val nameResource: Int) : NamedItem {
    DRIVING_LICENSE(value = 1, nameResource = R.string.driving_license),
    PERSONAL_DOCUMENT(value = 2, nameResource = R.string.personal_document),
    LICENSE_PLATE(value = 3, nameResource = R.string.license_plate),
}
