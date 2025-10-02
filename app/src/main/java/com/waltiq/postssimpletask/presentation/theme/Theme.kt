package com.waltiq.postssimpletask.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2B4C9A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE4F9),
    onPrimaryContainer = Color(0xFF0A1C3A),

    secondary = Color(0xFFD4AF37),
    onSecondary = Color(0xFF3B2F0B),
    secondaryContainer = Color(0xFFFFF7E1),
    onSecondaryContainer = Color(0xFF2A2107),

    background = Color(0xFFF9FAFB),
    onBackground = Color(0xFF1A1A1A),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1A1A),

    tertiary = Color(0xFF4FB29D),
    onTertiary = Color(0xFFFFFFFF),

    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF)
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8DA6E5),
    onPrimary = Color(0xFF0A1C3A),
    primaryContainer = Color(0xFF2B4C9A),
    onPrimaryContainer = Color(0xFFDCE4F9),

    secondary = Color(0xFFE6C96D),
    onSecondary = Color(0xFF2A2107),
    secondaryContainer = Color(0xFF4D3B0B),
    onSecondaryContainer = Color(0xFFFFF7E1),

    background = Color(0xFF121212),
    onBackground = Color(0xFFEAEAEA),

    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFEAEAEA),

    tertiary = Color(0xFF71D2BE),
    onTertiary = Color(0xFF003731),

    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410)
)

@Composable
fun PostsSimpleTaskTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}