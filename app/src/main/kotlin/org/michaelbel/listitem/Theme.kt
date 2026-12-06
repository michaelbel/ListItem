package org.michaelbel.listitem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val darkColorScheme = darkColorScheme().copy(
        background = Color(0xFF000000),
        secondary = Color(0xFF0D0D0D),
        surfaceContainerHighest = Color(0xFF212121)
    )
    val lightColorScheme = lightColorScheme().copy(
        background = Color(0xFFF0F0F0),
        secondary = Color(0xFFF8F8F8),
        surfaceContainerHighest = Color(0xFFFFFFFF)
    )

    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) darkColorScheme else lightColorScheme,
        content = content
    )
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 4.dp)
    )
}
