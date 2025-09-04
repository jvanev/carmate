package com.jvanev.android.carmate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun CarMateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        shapes = Shapes,
        typography = Typography,
        content = content,
    )
}
