package com.jvanev.android.carmate.data.model

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.createBitmap

data class IdentifiableCaptcha(val id: String, val captchaImage: ImageBitmap) {
    companion object {
        val DefaultInstance = IdentifiableCaptcha(
            id = "",
            captchaImage = createBitmap(215, 80).asImageBitmap(),
        )
    }
}
