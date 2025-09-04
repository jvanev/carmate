package com.jvanev.android.carmate.ui.screen.inspection

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.createBitmap
import androidx.lifecycle.viewModelScope
import com.jvanev.android.carmate.data.model.InspectionCheckResult
import com.jvanev.android.carmate.data.repository.InspectionRepository
import com.jvanev.android.carmate.ui.screen.util.BaseViewModel
import com.jvanev.android.carmate.util.toEnglishLicensePlate
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class InspectionScreenViewModel @Inject constructor(
    private val inspectionRepository: InspectionRepository,
) : BaseViewModel() {
    var checkResult by mutableStateOf<InspectionCheckResult>(InspectionCheckResult.Undefined)
        private set

    var captchaImage by mutableStateOf(createBitmap(54, 29).asImageBitmap())
        private set

    var inspectionNotFound by mutableStateOf(false)
        private set

    init {
        reloadCaptchaImage()
    }

    fun reloadCaptchaImage() {
        clearError()
        viewModelScope.launchRequest {
            captchaImage = inspectionRepository.getCaptchaImage()
        }
    }

    fun checkInspection(licensePlate: String, captchaCode: String) {
        clearError()
        viewModelScope.launchRequest {
            checkResult = inspectionRepository
                .checkInspection(licensePlate.toEnglishLicensePlate(), captchaCode)
            inspectionNotFound = checkResult == InspectionCheckResult.Undefined

            if (inspectionNotFound) {
                captchaImage = inspectionRepository.getCaptchaImage()
            }
        }
    }

    fun clearResult() {
        checkResult = InspectionCheckResult.Undefined

        reloadCaptchaImage()
    }

    fun clearError() {
        inspectionNotFound = false
        clearConnectionError()
    }
}
