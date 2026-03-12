package com.example.rickandmortyapp.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

import androidx.compose.ui.graphics.Color

private val Black     = Color(0xFF000000)
private val White     = Color(0xFFFFFFFF)
private val OffWhite  = Color(0xFFF5F5F5)
private val LightGray = Color(0xFFE0E0E0)
private val DarkGray  = Color(0xFF1A1A1A)
private val MidGray   = Color(0xFF6B6B6B)

private val RickMortyColorScheme = lightColorScheme(
    primary          = Black,
    onPrimary        = White,
    secondary        = DarkGray,
    onSecondary      = White,
    background       = White,
    onBackground     = Black,
    surface          = OffWhite,
    onSurface        = Black,
    surfaceVariant   = LightGray,
    onSurfaceVariant = DarkGray,
    outline          = MidGray
)

@Composable
fun RickMortyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RickMortyColorScheme,
        content = content
    )
}

