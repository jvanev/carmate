package com.jvanev.android.carmate.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun CaptchaProtectedForm(
    captchaImage: ImageBitmap,
    onReloadCaptcha: () -> Unit,
    onSubmit: (String, String) -> Unit,
    enabled: Boolean = true,
    licensePlateInvalid: Boolean = false,
    captchaInvalid: Boolean = false,
    showProgressIndicator: Boolean = false,
) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.container)) {
        var licensePlate by remember { mutableStateOf("") }
        var captchaCode by remember(enabled) { mutableStateOf("") }

        AppTextField(
            value = licensePlate,
            onValueChange = { licensePlate = it.uppercase() },
            enabled = enabled,
            placeholder = stringResource(R.string.license_plate_placeholder),
            showClearButton = true,
            leadingIcon = {
                Icon(imageVector = Icons.Default.Abc, contentDescription = null)
            },
            isError = licensePlateInvalid,
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                imeAction = ImeAction.Next,
            ),
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens.Spacing.container),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppTextField(
                value = captchaCode,
                onValueChange = { captchaCode = it },
                modifier = Modifier.weight(1f),
                enabled = enabled,
                placeholder = stringResource(R.string.captcha_code_placeholder),
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Shield, contentDescription = null)
                },
                isError = captchaInvalid,
                keyboardOptions = KeyboardOptions(
                    autoCorrectEnabled = false,
                    imeAction = ImeAction.Go,
                ),
                keyboardActions = KeyboardActions(
                    onGo = {
                        onSubmit(licensePlate, captchaCode)
                    },
                )
            )
            Image(
                bitmap = captchaImage,
                contentDescription = null,
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .height(TextFieldDefaults.MinHeight)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                        shape = MaterialTheme.shapes.medium,
                    )
                    .clickable(
                        interactionSource = null,
                        indication = null,
                        onClick = { if (enabled) onReloadCaptcha() },
                    ),
                contentScale = ContentScale.FillHeight,
            )
        }
        AppButton(
            label = stringResource(R.string.check),
            onClick = { onSubmit(licensePlate, captchaCode) },
            enabled = enabled && licensePlate.isNotBlank() && captchaCode.isNotBlank(),
            showProgressIndicator = showProgressIndicator,
        )
    }
}
