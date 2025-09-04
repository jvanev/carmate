package com.jvanev.android.carmate.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
fun MessageBox(message: String, icon: @Composable () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = Dimens.ShadowElevation.box,
    ) {
        Row(
            modifier = Modifier
                .padding(Dimens.Padding.content)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.Spacing.content),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon()
            Text(text = message)
        }
    }
}
