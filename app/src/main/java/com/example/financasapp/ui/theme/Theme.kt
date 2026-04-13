package com.example.financasapp.ui.theme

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

private val DarkColorScheme = darkColorScheme(
    primary            = Green80,
    onPrimary          = Color(0xFF003822),
    primaryContainer   = Color(0xFF005234),
    onPrimaryContainer = Color(0xFFBBF7D0),
    secondary          = Teal80,
    onSecondary        = Color(0xFF003731),
    tertiary           = Blue80,
    onTertiary         = Color(0xFF003063),
    background         = Color(0xFF0F172A),
    surface            = Color(0xFF1E293B),
    surfaceVariant     = Color(0xFF283447),
    onBackground       = Color(0xFFE2E8F0),
    onSurface          = Color(0xFFE2E8F0),
    onSurfaceVariant   = Color(0xFF94A3B8),
    outline            = Color(0xFF475569),
    error              = Color(0xFFFCA5A5),
    onError            = Color(0xFF7F1D1D),
    errorContainer     = Color(0xFF991B1B),
    onErrorContainer   = Color(0xFFFEE2E2)
)

private val LightColorScheme = lightColorScheme(
    primary            = Green40,
    onPrimary          = Color.White,
    primaryContainer   = Color(0xFFD1FAE5),
    onPrimaryContainer = Color(0xFF064E3B),
    secondary          = Teal40,
    onSecondary        = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = Color(0xFF042F2E),
    tertiary           = Blue40,
    onTertiary         = Color.White,
    tertiaryContainer  = Color(0xFFDBEAFE),
    onTertiaryContainer = Color(0xFF1E3A8A),
    background         = Color(0xFFF8FAFC),
    surface            = Color(0xFFFFFFFF),
    surfaceVariant     = Color(0xFFF1F5F9),
    onBackground       = Color(0xFF0F172A),
    onSurface          = Color(0xFF0F172A),
    onSurfaceVariant   = Color(0xFF475569),
    outline            = Color(0xFFCBD5E1),
    error              = ExpenseRed,
    onError            = Color.White,
    errorContainer     = Color(0xFFFEE2E2),
    onErrorContainer   = Color(0xFF7F1D1D)
)

@Composable
fun Atividade2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Cores dinamicas estao disponiveis no Android 12+
    dynamicColor: Boolean = false,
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