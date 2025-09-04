package com.jvanev.android.carmate.ui.screen.fines

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Abc
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Euro
import androidx.compose.material.icons.rounded.LocalPolice
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded._123
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.data.model.Fine
import com.jvanev.android.carmate.data.model.FineCheckResult
import com.jvanev.android.carmate.data.model.FineCheckType
import com.jvanev.android.carmate.ui.component.AppButton
import com.jvanev.android.carmate.ui.component.AppTextField
import com.jvanev.android.carmate.ui.component.DebugDialog
import com.jvanev.android.carmate.ui.component.DropdownMenu
import com.jvanev.android.carmate.ui.component.MessageBox
import com.jvanev.android.carmate.ui.component.ResultBox
import com.jvanev.android.carmate.ui.component.ResultContainer
import com.jvanev.android.carmate.ui.component.ResultRow
import com.jvanev.android.carmate.ui.component.ResultSection
import com.jvanev.android.carmate.ui.component.ScrollableBox
import com.jvanev.android.carmate.ui.theme.DarkGreen
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun FinesScreen(viewModel: FinesScreenViewModel, snackbarHostState: SnackbarHostState) {
    val context = LocalContext.current

    LaunchedEffect(viewModel.connectionUnavailable) {
        if (viewModel.connectionUnavailable) {
            snackbarHostState.showSnackbar(message = context.getString(R.string.connection_lost))
            viewModel.clearConnectionError()
        }
    }

    when (val checkResult = viewModel.checkResult) {
        is FineCheckResult.Success -> if (checkResult.hasFines) {
            FineDetails(result = checkResult, onClear = viewModel::clearResult)
        } else {
            ScrollableBox {
                ResultContainer(onClear = viewModel::clearResult) {
                    MessageBox(
                        message = stringResource(R.string.fine_check_no_fines),
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = DarkGreen,
                            )
                        },
                    )
                }
            }
        }

        is FineCheckResult.Failure ->
            ScrollableBox {
                ResultContainer(onClear = viewModel::clearResult) {
                    MessageBox(
                        message = stringResource(R.string.fine_check_error),
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.Warning,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                            )
                        },
                    )
                }
            }

        is FineCheckResult.Undefined ->
            ScrollableBox {
                FineCheckForm(
                    loading = viewModel.loading,
                    onSubmit = viewModel::checkFines,
                )
            }
    }

    DebugDialog(message = viewModel.debugMessage, onDismissRequest = viewModel::clearDebugMessage)
}

@Composable
private fun FineDetails(result: FineCheckResult.Success, onClear: () -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(Dimens.Padding.layout),
        verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.container),
    ) {
        for (group in result.fineGroups) {
            item {
                ResultSection(
                    label = {
                        Text(text = stringResource(group.groupName))
                    }
                ) {
                    for (fine in group.fines) {
                        FineItem(fine)
                    }
                }
            }
        }

        item {
            AppButton(label = stringResource(R.string.new_check), onClick = onClear)
        }
    }
}

@Suppress("NOTHING_TO_INLINE")
@Composable
private inline fun FineItem(fine: Fine) {
    ResultBox {
        Text(text = fine.documentNumber)
        Spacer(modifier = Modifier.size(Dimens.Spacing.content))
        ResultRow(
            value = fine.breachOfOrder,
            label = stringResource(R.string.fine_reason),
            icon = Icons.Rounded.LocalPolice,
        )
        HorizontalDivider()
        ResultRow(
            value = fine.amount,
            label = stringResource(R.string.fine_amount),
            icon = Icons.Rounded.Euro,
        )
        HorizontalDivider()
        ResultRow(
            value = fine.discount,
            label = stringResource(R.string.fine_discount),
            icon = Icons.Rounded.Euro,
        )
        HorizontalDivider()
        ResultRow(
            value = fine.issueDate,
            label = stringResource(R.string.fine_issue_date),
            icon = Icons.Rounded.CalendarMonth,
        )

        if (fine.breachDate != null) {
            HorizontalDivider()
            ResultRow(
                value = fine.breachDate,
                label = stringResource(R.string.fine_date),
                icon = Icons.Rounded.CalendarMonth,
            )
        }

        if (fine.vehicleNumber != null) {
            HorizontalDivider()
            ResultRow(
                value = fine.vehicleNumber,
                label = stringResource(R.string.license_plate),
                icon = Icons.Rounded.Abc,
            )
        }
    }
}

private val checkTypes = listOf(
    FineCheckType.DRIVING_LICENSE,
    FineCheckType.PERSONAL_DOCUMENT,
    FineCheckType.LICENSE_PLATE,
)

@Composable
private fun FineCheckForm(loading: Boolean, onSubmit: (FineCheckType, String, String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.container)) {
        var selectedCheckType by rememberSaveable { mutableIntStateOf(0) }

        DropdownMenu(
            items = checkTypes,
            selectedItemIndex = selectedCheckType,
            onItemSelected = { selectedCheckType = it },
            label = { Text(text = stringResource(R.string.check_by_label)) },
        )

        var personalId by rememberSaveable { mutableStateOf("") }

        AppTextField(
            value = personalId,
            onValueChange = { personalId = it },
            enabled = !loading,
            placeholder = stringResource(R.string.personal_identification_placeholder),
            showClearButton = true,
            leadingIcon = { Icon(imageVector = Icons.Rounded._123, contentDescription = null) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next,
            ),
        )

        var checkValue by rememberSaveable(selectedCheckType) { mutableStateOf("") }
        val currentCheckType = checkTypes[selectedCheckType]
        val isTextType = currentCheckType == FineCheckType.LICENSE_PLATE
        val isInputValid = personalId.isNotBlank() && checkValue.isNotBlank()

        AppTextField(
            value = checkValue,
            onValueChange = { checkValue = if (isTextType) it.uppercase() else it },
            enabled = !loading,
            placeholder = when (currentCheckType) {
                FineCheckType.DRIVING_LICENSE ->
                    stringResource(R.string.driving_license_placeholder)

                FineCheckType.PERSONAL_DOCUMENT ->
                    stringResource(R.string.personal_document_placeholder)

                FineCheckType.LICENSE_PLATE ->
                    stringResource(R.string.license_plate_placeholder)
            },
            showClearButton = true,
            leadingIcon = {
                Icon(
                    imageVector = if (isTextType) Icons.Rounded.Abc else Icons.Rounded._123,
                    contentDescription = null,
                )
            },
            keyboardOptions = KeyboardOptions(
                capitalization = if (isTextType) {
                    KeyboardCapitalization.Characters
                } else {
                    KeyboardCapitalization.Unspecified
                },
                keyboardType = if (isTextType) KeyboardType.Text else KeyboardType.Number,
                imeAction = if (isInputValid) ImeAction.Go else ImeAction.Unspecified,
            ),
            keyboardActions = KeyboardActions(
                onGo = { onSubmit(currentCheckType, personalId, checkValue) },
            ),
        )
        AppButton(
            label = stringResource(R.string.check),
            onClick = { onSubmit(currentCheckType, personalId, checkValue) },
            enabled = !loading && isInputValid,
            showProgressIndicator = loading,
        )
    }
}
