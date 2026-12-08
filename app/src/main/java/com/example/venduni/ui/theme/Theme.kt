package com.example.venduni.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Esquema de colores propio de VendUni (sin colores dinámicos ni modo oscuro,
// para que la app siempre conserve su identidad visual)
private val ColoresVendUni = lightColorScheme(
    primary = Morado,
    onPrimary = Color.White,
    primaryContainer = MoradoClaro,
    onPrimaryContainer = Morado,
    secondary = Mango,
    onSecondary = Tinta,
    tertiary = Coral,
    onTertiary = Color.White,
    background = Crema,
    onBackground = Tinta,
    surface = Color.White,
    onSurface = Tinta,
    error = Coral,
)

@Composable
fun VendUniTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColoresVendUni,
        typography = Typography,
        content = content
    )
}
