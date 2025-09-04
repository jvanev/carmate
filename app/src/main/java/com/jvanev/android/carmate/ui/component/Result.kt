package com.jvanev.android.carmate.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun ResultContainer(
    onClear: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.container),
    ) {
        content()
        AppButton(label = stringResource(R.string.new_check), onClick = onClear)
    }
}

@Composable
inline fun ResultSection(
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.content),
    ) {
        label()
        content()
    }
}

@Composable
fun ResultBox(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = Dimens.ShadowElevation.box,
    ) {
        Column(
            modifier = Modifier
                .padding(Dimens.Padding.content)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.content),
        ) {
            content()
        }
    }
}

@Composable
fun ResultRow(value: String, label: String, icon: Painter, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(Dimens.Spacing.content)) {
        Icon(painter = icon, contentDescription = null)
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.content)) {
            Text(text = label, style = MaterialTheme.typography.labelSmall)
            Text(text = value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ResultRow(value: String, label: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(Dimens.Spacing.content)) {
        Icon(imageVector = icon, contentDescription = null)
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.Spacing.content)) {
            Text(text = label, style = MaterialTheme.typography.labelSmall)
            Text(text = value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
