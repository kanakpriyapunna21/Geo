package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
      primary = PrimaryOrange,
      secondary = CardDark,
      tertiary = PrimaryOrangeVariant,
      background = BackgroundDark,
      surface = BackgroundDark,
      surfaceVariant = CardDark,
      onPrimary = BackgroundDark,
      onSecondary = TextPrimary,
      onBackground = TextPrimary,
      onSurface = TextPrimary,
      onSurfaceVariant = TextSecondary,
      error = ErrorRed,
      outline = StrokeDark
  )

@Composable
fun MyApplicationTheme(
  content: @Composable () -> Unit,
) {
  val colorScheme = DarkColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
