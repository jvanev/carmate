package com.jvanev.android.carmate.ui.screen.vignette

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Label
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.data.model.VignetteCheckResult
import com.jvanev.android.carmate.ui.component.AppButton
import com.jvanev.android.carmate.ui.component.AppTextField
import com.jvanev.android.carmate.ui.component.DebugDialog
import com.jvanev.android.carmate.ui.component.MessageBox
import com.jvanev.android.carmate.ui.component.ResultBox
import com.jvanev.android.carmate.ui.component.ResultContainer
import com.jvanev.android.carmate.ui.component.ResultRow
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun VignetteScreen(viewModel: VignetteScreenViewModel, snackbarHostState: SnackbarHostState) {
    val context = LocalContext.current

    LaunchedEffect(viewModel.connectionUnavailable) {
        if (viewModel.connectionUnavailable) {
            snackbarHostState.showSnackbar(message = context.getString(R.string.connection_lost))
            viewModel.clearConnectionError()
        }
    }

    when (val checkResult = viewModel.checkResult) {
        is VignetteCheckResult.Success -> ResultContainer(onClear = viewModel::clearResult) {
            VignetteDetails(vignette = checkResult)
        }

        is VignetteCheckResult.Failure -> ResultContainer(onClear = viewModel::clearResult) {
            MessageBox(
                message = stringResource(
                    R.string.vignette_missing,
                    viewModel.lastCheckedLicensePlate,
                ),
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                    )
                },
            )
        }

        is VignetteCheckResult.Undefined -> VignetteForm(
            loading = viewModel.loading,
            onSubmit = viewModel::checkVignette,
        )
    }

    DebugDialog(message = viewModel.debugMessage, onDismissRequest = viewModel::clearDebugMessage)
}

@Composable
private fun VignetteDetails(vignette: VignetteCheckResult.Success) {
    ResultBox {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = stringResource(R.string.vignette_number, vignette.id))
            Text(text = vignette.licensePlate)
        }
        Spacer(modifier = Modifier.size(Dimens.Spacing.content))
        ResultRow(
            value = vignette.validFrom,
            label = stringResource(R.string.vignette_valid_from),
            icon = Icons.Rounded.CalendarMonth,
        )
        HorizontalDivider()
        ResultRow(
            value = vignette.validTo,
            label = stringResource(R.string.vignette_valid_to),
            icon = Icons.Rounded.CalendarMonth,
        )
        HorizontalDivider()
        ResultRow(
            value = vignette.vehicleClass,
            label = stringResource(R.string.vignette_vehicle_class),
            icon = Icons.AutoMirrored.Rounded.Label,
        )
        HorizontalDivider()
        ResultRow(
            value = vignette.emissionsClass,
            label = stringResource(R.string.vignette_vehicle_emissions),
            icon = Icons.Rounded.Eco,
        )
        HorizontalDivider()
        Spacer(modifier = Modifier.size(Dimens.Spacing.content))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = vignette.status)
            Text(text = stringResource(R.string.vignette_price, vignette.price, vignette.currency))
        }
    }
}

@Composable
private fun VignetteForm(loading: Boolean, onSubmit: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.container)) {
        var licensePlate by remember { mutableStateOf("") }

        AppTextField(
            value = licensePlate,
            onValueChange = { licensePlate = it.uppercase() },
            enabled = !loading,
            placeholder = stringResource(R.string.license_plate_placeholder),
            showClearButton = true,
            leadingIcon = {
                Icon(imageVector = Icons.Default.Abc, contentDescription = null)
            },
            keyboardOptions = KeyboardOptions(autoCorrectEnabled = false, imeAction = ImeAction.Go),
            keyboardActions = KeyboardActions(onGo = { onSubmit(licensePlate) }),
        )
        AppButton(
            label = stringResource(R.string.check),
            onClick = { onSubmit(licensePlate) },
            enabled = licensePlate.isNotBlank(),
            showProgressIndicator = loading,
        )
    }
}
