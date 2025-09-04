package com.jvanev.android.carmate.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.jvanev.android.carmate.ui.theme.Dimens

@Composable
inline fun ScrollableBox(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = modifier
            .verticalScroll(state = rememberScrollState())
            .padding(horizontal = Dimens.Padding.layout)
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
        content = content,
    )
}
