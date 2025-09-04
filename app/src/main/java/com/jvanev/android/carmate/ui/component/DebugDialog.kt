package com.jvanev.android.carmate.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jvanev.android.carmate.BuildConfig
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.data.model.DebugMessage

@Composable
@Suppress("NOTHING_TO_INLINE")
inline fun DebugDialog(
    message: DebugMessage?,
    noinline onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (BuildConfig.DEBUG_ENABLED && message != null) {
        AlertDialog(
            onDismissRequest = onDismissRequest,
            confirmButton = {
                TextButton(onClick = onDismissRequest) {
                    Text(text = stringResource(R.string.ok))
                }
            },
            modifier = modifier,
            icon = {
                Icon(imageVector = Icons.Rounded.BugReport, contentDescription = null)
            },
            title = {
                Text(text = message.title)
            },
            text = {
                Text(text = message.body)
            },
            tonalElevation = 0.dp,
        )
    }
}
