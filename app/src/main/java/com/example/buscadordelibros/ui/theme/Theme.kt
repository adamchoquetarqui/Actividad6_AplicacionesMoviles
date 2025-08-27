package com.example.buscadordelibros.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Esquema de colores claro con colores institucionales UPDS
private val LightColorScheme = lightColorScheme(
    primary = UpdsBlue,                    // Azul principal para botones y elementos destacados
    onPrimary = UpdsWhite,                 // Texto sobre azul
    primaryContainer = UpdsBlueLight,       // Contenedor azul más claro
    onPrimaryContainer = UpdsWhite,        // Texto sobre contenedor azul
    
    secondary = UpdsGreen,                 // Verde para elementos secundarios
    onSecondary = UpdsWhite,               // Texto sobre verde
    secondaryContainer = UpdsGreenLight,   // Contenedor verde más claro
    onSecondaryContainer = UpdsWhite,      // Texto sobre contenedor verde
    
    tertiary = UpdsRed,                    // Rojo para acentos y acciones importantes
    onTertiary = UpdsWhite,                // Texto sobre rojo
    tertiaryContainer = UpdsRedLight,      // Contenedor rojo más claro
    onTertiaryContainer = UpdsWhite,       // Texto sobre contenedor rojo
    
    background = UpdsWhite,                // Fondo principal blanco
    onBackground = UpdsOnSurface,          // Texto sobre fondo blanco
    surface = UpdsSurface,                 // Superficie de tarjetas
    onSurface = UpdsOnSurface,             // Texto sobre superficie
    surfaceVariant = UpdsSurfaceVariant,   // Superficie variante para elementos secundarios
    onSurfaceVariant = UpdsOnSurfaceVariant, // Texto secundario
    
    error = UpdsRed,                       // Rojo para errores
    onError = UpdsWhite,                   // Texto sobre error
    errorContainer = UpdsRedLight,         // Contenedor de error más claro
    onErrorContainer = UpdsWhite,          // Texto sobre contenedor de error
    
    outline = UpdsBlueLight,               // Contorno azul claro
    outlineVariant = UpdsGreenLight        // Contorno variante verde claro
)

@Composable
fun BuscadorDeLibrosTheme(
    // Forzar tema claro para mostrar mejor los colores institucionales UPDS
    darkTheme: Boolean = false, // Siempre false para mantener colores UPDS
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Deshabilitar colores dinámicos para mantener UPDS
    content: @Composable () -> Unit
) {
    // Siempre usar el esquema de colores claro con colores institucionales UPDS
    val colorScheme = LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Status bar en azul UPDS
            window.statusBarColor = colorScheme.primary.toArgb()
            // Navigation bar en blanco UPDS
            window.navigationBarColor = colorScheme.background.toArgb()
            // Status bar con texto blanco para mejor contraste
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}