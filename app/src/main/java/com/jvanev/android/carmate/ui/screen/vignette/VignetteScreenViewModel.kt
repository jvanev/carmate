package com.jvanev.android.carmate.ui.screen.vignette

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.jvanev.android.carmate.data.model.VignetteCheckResult
import com.jvanev.android.carmate.data.repository.VignetteRepository
import com.jvanev.android.carmate.ui.screen.util.BaseViewModel
import com.jvanev.android.carmate.util.toEnglishLicensePlate
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class VignetteScreenViewModel @Inject constructor(
    private val vignetteRepository: VignetteRepository,
) : BaseViewModel() {
    var checkResult by mutableStateOf<VignetteCheckResult>(VignetteCheckResult.Undefined)
        private set

    var lastCheckedLicensePlate by mutableStateOf("")
        private set

    fun checkVignette(licensePlate: String) {
        viewModelScope.launchRequest {
            checkResult = vignetteRepository.checkVignette(licensePlate.toEnglishLicensePlate())
            lastCheckedLicensePlate = licensePlate
        }
    }

    fun clearResult() {
        checkResult = VignetteCheckResult.Undefined
        lastCheckedLicensePlate = ""
    }
}
