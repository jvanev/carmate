package com.jvanev.android.carmate.ui.screen.insurance

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.data.model.InsuranceCheckResult
import com.jvanev.android.carmate.ui.component.CaptchaProtectedForm
import com.jvanev.android.carmate.ui.component.DebugDialog
import com.jvanev.android.carmate.ui.component.MessageBox
import com.jvanev.android.carmate.ui.component.ResultBox
import com.jvanev.android.carmate.ui.component.ResultContainer
import com.jvanev.android.carmate.ui.component.ResultRow
import com.jvanev.android.carmate.ui.theme.DarkGreen
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun InsuranceScreen(viewModel: InsuranceScreenViewModel, snackbarHostState: SnackbarHostState) {
    val context = LocalContext.current

    LaunchedEffect(viewModel.connectionUnavailable) {
        if (viewModel.connectionUnavailable) {
            snackbarHostState.showSnackbar(message = context.getString(R.string.connection_lost))
            viewModel.clearConnectionError()
        }
    }

    when (val checkResult = viewModel.checkResult) {
        is InsuranceCheckResult.Success -> ResultContainer(onClear = viewModel::clearResult) {
            InsuranceDetails(result = checkResult)
        }

        is InsuranceCheckResult.Failure -> ResultContainer(onClear = viewModel::clearResult) {
            MessageBox(
                message = checkResult.message,
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                    )
                },
            )
        }

        is InsuranceCheckResult.Undefined -> CaptchaProtectedForm(
            captchaImage = viewModel.captcha.captchaImage,
            onReloadCaptcha = viewModel::reloadCaptchaImage,
            onSubmit = viewModel::checkInsurance,
            enabled = !viewModel.loading,
            showProgressIndicator = viewModel.loading
        )
    }

    DebugDialog(message = viewModel.debugMessage, onDismissRequest = viewModel::clearDebugMessage)
}

@Composable
private fun InsuranceDetails(result: InsuranceCheckResult.Success) {
    ResultBox {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(text = result.licensePlate)
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = DarkGreen,
            )
        }
        Spacer(modifier = Modifier.size(Dimens.Spacing.content))
        ResultRow(
            value = result.insuranceCompany,
            label = stringResource(R.string.insurance_company),
            icon = Icons.Rounded.HealthAndSafety,
        )
        HorizontalDivider()
        ResultRow(
            value = result.validFrom,
            label = stringResource(R.string.insurance_valid_from),
            icon = Icons.Rounded.CalendarMonth,
        )
        HorizontalDivider()
        ResultRow(
            value = result.validTo,
            label = stringResource(R.string.insurance_valid_to),
            icon = Icons.Rounded.CalendarMonth,
        )
    }
}
