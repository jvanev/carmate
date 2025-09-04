package com.jvanev.android.carmate.ui.screen.fines

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.jvanev.android.carmate.data.model.FineCheckResult
import com.jvanev.android.carmate.data.model.FineCheckType
import com.jvanev.android.carmate.data.repository.FineRepository
import com.jvanev.android.carmate.ui.screen.util.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FinesScreenViewModel @Inject constructor(
    private val fineRepository: FineRepository,
) : BaseViewModel() {
    var checkResult by mutableStateOf<FineCheckResult>(FineCheckResult.Undefined)
        private set

    fun checkFines(checkType: FineCheckType, pin: String, value: String) {
        viewModelScope.launchRequest {
            checkResult = fineRepository.checkFines(checkType, pin, value)
        }
    }

    fun clearResult() {
        checkResult = FineCheckResult.Undefined
    }
}
