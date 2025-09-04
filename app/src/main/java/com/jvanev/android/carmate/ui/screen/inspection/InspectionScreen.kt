package com.jvanev.android.carmate.ui.screen.inspection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Tag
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
import com.jvanev.android.carmate.data.model.InspectionCheckResult
import com.jvanev.android.carmate.ui.component.CaptchaProtectedForm
import com.jvanev.android.carmate.ui.component.DebugDialog
import com.jvanev.android.carmate.ui.component.ResultBox
import com.jvanev.android.carmate.ui.component.ResultContainer
import com.jvanev.android.carmate.ui.component.ResultRow
import com.jvanev.android.carmate.ui.theme.DarkGreen
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun InspectionScreen(viewModel: InspectionScreenViewModel, snackbarHostState: SnackbarHostState) {
    val context = LocalContext.current

    LaunchedEffect(
        viewModel.checkResult,
        viewModel.connectionUnavailable,
        viewModel.inspectionNotFound,
    ) {
        val checkResult = viewModel.checkResult

        if (checkResult is InspectionCheckResult.Failure) {
            when {
                !checkResult.licensePlateValid -> snackbarHostState
                    .showSnackbar(message = context.getString(R.string.invalid_license_plate))

                !checkResult.captchaValid -> snackbarHostState
                    .showSnackbar(message = context.getString(R.string.invalid_captcha))
            }
        }

        when {
            viewModel.connectionUnavailable -> {
                snackbarHostState.showSnackbar(message = context.getString(R.string.connection_lost))
                viewModel.clearError()
            }

            viewModel.inspectionNotFound -> {
                snackbarHostState.showSnackbar(
                    message = context.getString(R.string.invalid_license_plate),
                )
                viewModel.clearError()
            }
        }
    }

    when (val checkResult = viewModel.checkResult) {
        is InspectionCheckResult.Success -> ResultContainer(onClear = viewModel::clearResult) {
            InspectionDetails(result = checkResult)
        }

        is InspectionCheckResult.Failure -> CaptchaProtectedForm(
            captchaImage = viewModel.captchaImage,
            onReloadCaptcha = viewModel::reloadCaptchaImage,
            onSubmit = viewModel::checkInspection,
            enabled = !viewModel.loading,
            licensePlateInvalid = !checkResult.licensePlateValid,
            captchaInvalid = !checkResult.captchaValid,
            showProgressIndicator = viewModel.loading,
        )

        is InspectionCheckResult.Undefined -> CaptchaProtectedForm(
            captchaImage = viewModel.captchaImage,
            onReloadCaptcha = viewModel::reloadCaptchaImage,
            onSubmit = viewModel::checkInspection,
            enabled = !viewModel.loading,
            showProgressIndicator = viewModel.loading,
        )
    }

    DebugDialog(message = viewModel.debugMessage, onDismissRequest = viewModel::clearDebugMessage)
}

@Composable
private fun InspectionDetails(result: InspectionCheckResult.Success) {
    ResultBox {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(text = result.licensePlate)

            if (result.isValid) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = DarkGreen,
                )
            } else {
                Icon(
                    imageVector = Icons.Rounded.Warning,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                )
            }
        }
        Spacer(modifier = Modifier.size(Dimens.Spacing.content))
        ResultRow(
            value = result.nextInspectionDate,
            label = if (result.isValid) {
                stringResource(R.string.inspection_valid)
            } else {
                stringResource(R.string.inspection_expired)
            },
            icon = Icons.Rounded.CalendarMonth,
        )
        HorizontalDivider()
        ResultRow(
            value = result.vin,
            label = stringResource(R.string.inspection_vin),
            icon = Icons.Rounded.Tag,
        )
        HorizontalDivider()
        ResultRow(
            value = result.ecoCategory?.toString() ?: stringResource(R.string.no_data),
            label = stringResource(R.string.inspection_eco_group),
            icon = Icons.Rounded.Eco,
        )
    }
}
