package com.example.beautystore.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Purple700 = Color(0xFF3700B3)
val Purple500 = Color(0xFF6200EE)
val Purple200 = Color(0xFFBB86FC)
val AppBgColor = Color(0xFFF0EFF2)

private val DarkColorScheme = darkColorScheme(
    primary = Purple200,
    secondary = Color(0xFF03DAC5),
    background = AppBgColor
)

private val LightColorScheme = lightColorScheme(
    primary = Purple500,
    secondary = Color(0xFF018786),
    background = AppBgColor
)

@Composable
fun BeautyStoreTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}