package com.akshat.essentials.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EssentialsColors = lightColorScheme(
    primary = Color(0xFF2563EB),
    secondary = Color(0xFF0F766E),
    tertiary = Color(0xFF7C3AED),
    background = Color(0xFFFAFAFA),
    surface = Color.White,
)

@Composable
fun EssentialsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EssentialsColors,
        content = content,
    )
}

