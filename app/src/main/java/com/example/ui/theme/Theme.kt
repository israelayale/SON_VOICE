package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SonVoiceDarkColorScheme = darkColorScheme(
  primary = AccentBlue,
  secondary = AccentPurple,
  tertiary = AccentGreen,
  background = DarkNavy,
  surface = SurfaceNavy,
  onPrimary = Color.White,
  onSecondary = Color.White,
  onTertiary = Color.White,
  onBackground = TextPrimary,
  onSurface = TextPrimary
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Use custom Son Voice dark theme by default for premium branding
  content: @Composable () -> Unit
) {
  MaterialTheme(
    colorScheme = SonVoiceDarkColorScheme,
    typography = Typography,
    content = content
  )
}
