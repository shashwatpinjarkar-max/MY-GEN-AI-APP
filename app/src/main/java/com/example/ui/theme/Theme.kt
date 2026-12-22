package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightStudyColorScheme =
  lightColorScheme(
    primary = AcademicTeal,
    onPrimary = Color.White,
    primaryContainer = AcademicTealContainer,
    onPrimaryContainer = OnAcademicTealContainer,
    secondary = SaffronOchre,
    onSecondary = Color.White,
    secondaryContainer = SaffronContainer,
    onSecondaryContainer = OnSaffronContainer,
    tertiary = LedgerIndigo,
    onTertiary = Color.White,
    tertiaryContainer = LedgerIndigoContainer,
    onTertiaryContainer = OnLedgerIndigoContainer,
    background = StudyIvory,
    onBackground = StudyInk,
    surface = StudyPaper,
    onSurface = StudyInk,
    surfaceVariant = StudyParchment,
    onSurfaceVariant = StudyInkMuted,
    surfaceContainerLowest = StudyPaper,
    surfaceContainerLow = Color(0xFFFAF7F1),
    surfaceContainer = StudyParchment,
    surfaceContainerHigh = Color(0xFFECE8DE),
    surfaceContainerHighest = StudySand,
    outline = StudyOutline,
    outlineVariant = StudyOutlineSoft,
    error = StudyError,
    onError = Color.White,
    errorContainer = StudyErrorContainer,
    onErrorContainer = OnStudyErrorContainer,
  )

private val DarkStudyColorScheme =
  darkColorScheme(
    primary = DarkTealPrimary,
    onPrimary = Color(0xFF003735),
    primaryContainer = Color(0xFF0B4E4E),
    onPrimaryContainer = Color(0xFFCDECE9),
    secondary = DarkSaffronSecondary,
    onSecondary = Color(0xFF422800),
    secondaryContainer = Color(0xFF603D07),
    onSecondaryContainer = Color(0xFFFCE8C7),
    tertiary = DarkIndigoTertiary,
    onTertiary = Color(0xFF1A2D54),
    tertiaryContainer = Color(0xFF283D6B),
    onTertiaryContainer = Color(0xFFDBE4F8),
    background = DarkStudyCanvas,
    onBackground = Color(0xFFE7ECEB),
    surface = DarkStudySurface,
    onSurface = Color(0xFFE7ECEB),
    surfaceVariant = DarkStudyContainer,
    onSurfaceVariant = Color(0xFFAAB8B7),
    outline = Color(0xFF3E4C4B),
    outlineVariant = Color(0xFF2D3838),
    error = Color(0xFFF29A93),
    onError = Color(0xFF56130E),
    errorContainer = Color(0xFF72241F),
    onErrorContainer = Color(0xFFFADAD8),
  )

val StudyShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun HscCommerceTheme(
  darkTheme: Boolean = false,
  useDevanagariPrimary: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkStudyColorScheme else LightStudyColorScheme
  MaterialTheme(
    colorScheme = colorScheme,
    typography = buildAppTypography(useDevanagariPrimary = useDevanagariPrimary),
    shapes = StudyShapes,
    content = content,
  )
}
