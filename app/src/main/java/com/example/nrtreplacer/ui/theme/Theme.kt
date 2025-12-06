package com.example.nrtreplacer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun AshKickerTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = lightColorScheme() // Default light scheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
