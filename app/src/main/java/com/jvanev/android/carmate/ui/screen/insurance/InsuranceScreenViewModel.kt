package com.jvanev.android.carmate.ui.screen.insurance

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.jvanev.android.carmate.data.model.IdentifiableCaptcha
import com.jvanev.android.carmate.data.model.InsuranceCheckResult
import com.jvanev.android.carmate.data.repository.InsuranceRepository
import com.jvanev.android.carmate.ui.screen.util.BaseViewModel
import com.jvanev.android.carmate.util.toEnglishLicensePlate
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class InsuranceScreenViewModel @Inject constructor(
    private val insuranceRepository: InsuranceRepository,
) : BaseViewModel() {
    var captcha by mutableStateOf(IdentifiableCaptcha.DefaultInstance)
        private set

    var checkResult by mutableStateOf<InsuranceCheckResult>(InsuranceCheckResult.Undefined)
        private set

    init {
        reloadCaptchaImage()
    }

    fun reloadCaptchaImage() {
        viewModelScope.launchRequest {
            captcha = insuranceRepository.getCaptchaImage()
        }
    }

    fun checkInsurance(licensePlate: String, captchaCode: String) {
        viewModelScope.launchRequest {
            checkResult = insuranceRepository.checkInsurance(
                licensePlate = licensePlate.toEnglishLicensePlate(),
                captchaCode = captchaCode,
                captchaId = captcha.id,
            )
        }
    }

    fun clearResult() {
        checkResult = InsuranceCheckResult.Undefined

        reloadCaptchaImage()
    }
}
