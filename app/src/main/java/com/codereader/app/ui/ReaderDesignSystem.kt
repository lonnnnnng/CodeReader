package com.codereader.app.ui

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codereader.app.model.AppColorPalette
import com.codereader.app.model.ReaderTheme

private val LightBaseColors = lightColorScheme(
    primary = Color(0xFF0066CC),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE3EDFF),
    onPrimaryContainer = Color(0xFF135AC8),
    secondary = Color(0xFF52627F),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE6EAF4),
    onSecondaryContainer = Color(0xFF34425B),
    tertiary = Color(0xFF8A5A00),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE4AF),
    onTertiaryContainer = Color(0xFF4B3000),
    background = Color(0xFFF2F1F6),
    onBackground = Color(0xFF1C1D22),
    surface = Color(0xFFFCFAFD),
    onSurface = Color(0xFF1C1D22),
    surfaceVariant = Color(0xFFECEBF0),
    onSurfaceVariant = Color(0xFF62636D),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFCFAFD),
    surfaceContainer = Color(0xFFECEBF0),
    surfaceContainerHigh = Color(0xFFE4E3E9),
    surfaceContainerHighest = Color(0xFFD8D7DF),
    outline = Color(0xFF73747D),
    outlineVariant = Color(0xFFD8D7DF),
)

private val DarkBaseColors = darkColorScheme(
    primary = Color(0xFF9BC2FF),
    onPrimary = Color(0xFF003063),
    primaryContainer = Color(0xFF263C5B),
    onPrimaryContainer = Color(0xFFB4D0FF),
    secondary = Color(0xFFBBC6DB),
    onSecondary = Color(0xFF263142),
    secondaryContainer = Color(0xFF3A465B),
    onSecondaryContainer = Color(0xFFDDE5F8),
    tertiary = Color(0xFFE8C474),
    onTertiary = Color(0xFF3D2F00),
    tertiaryContainer = Color(0xFF58471B),
    onTertiaryContainer = Color(0xFFFFE9AF),
    background = Color(0xFF111214),
    onBackground = Color(0xFFF4F4F6),
    surface = Color(0xFF1D1E22),
    onSurface = Color(0xFFF4F4F6),
    surfaceVariant = Color(0xFF292A30),
    onSurfaceVariant = Color(0xFFB9BBC5),
    surfaceContainerLowest = Color(0xFF17181A),
    surfaceContainerLow = Color(0xFF1D1E22),
    surfaceContainer = Color(0xFF292A30),
    surfaceContainerHigh = Color(0xFF35363E),
    surfaceContainerHighest = Color(0xFF41424B),
    outline = Color(0xFF8B8D96),
    outlineVariant = Color(0xFF41424B),
)

private data class PaletteAccent(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
)

/** 应用配色只替换交互强调色，阅读表面和文字对比始终由统一亮暗基线兜底。 @author long */
internal fun appColorScheme(theme: ReaderTheme, palette: AppColorPalette): ColorScheme {
    val dark = theme.isDark
    val accent = when (palette) {
        AppColorPalette.EMERALD -> if (dark) {
            PaletteAccent(
                Color(0xFF79D8B8), Color(0xFF00382B), Color(0xFF164F40), Color(0xFFC6F5E4),
                Color(0xFFA9CCE0), Color(0xFF304B59), Color(0xFFD5EDF8),
            )
        } else {
            PaletteAccent(
                Color(0xFF0A7057), Color.White, Color(0xFFD7F3E8), Color(0xFF063C30),
                Color(0xFF315F7A), Color(0xFFDCEAF2), Color(0xFF15394D),
            )
        }

        AppColorPalette.OCEAN -> if (dark) {
            PaletteAccent(
                Color(0xFF9BC2FF), Color(0xFF003063), Color(0xFF263C5B), Color(0xFFB4D0FF),
                Color(0xFFBBC6DB), Color(0xFF3A465B), Color(0xFFDDE5F8),
            )
        } else {
            PaletteAccent(
                Color(0xFF0066CC), Color.White, Color(0xFFE3EDFF), Color(0xFF135AC8),
                Color(0xFF52627F), Color(0xFFE6EAF4), Color(0xFF34425B),
            )
        }

        AppColorPalette.AMBER -> if (dark) {
            PaletteAccent(
                Color(0xFFE8C474), Color(0xFF3D2F00), Color(0xFF58471B), Color(0xFFFFE9AF),
                Color(0xFFD6C89F), Color(0xFF514A38), Color(0xFFF3E8CA),
            )
        } else {
            PaletteAccent(
                Color(0xFF805600), Color.White, Color(0xFFFFE4AF), Color(0xFF4B3000),
                Color(0xFF665B3A), Color(0xFFEFE5C8), Color(0xFF3F3817),
            )
        }
    }
    val base = if (dark) DarkBaseColors else LightBaseColors
    return base.copy(
        primary = accent.primary,
        onPrimary = accent.onPrimary,
        primaryContainer = accent.primaryContainer,
        onPrimaryContainer = accent.onPrimaryContainer,
        secondary = accent.secondary,
        secondaryContainer = accent.secondaryContainer,
        onSecondaryContainer = accent.onSecondaryContainer,
    )
}

internal fun paletteSwatch(palette: AppColorPalette, darkTheme: Boolean): Color =
    appColorScheme(if (darkTheme) ReaderTheme.DARCULA else ReaderTheme.HIGH_CONTRAST_LIGHT, palette).primary

internal val ReaderTypography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp,
    ),
    titleSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 21.sp, letterSpacing = 0.sp),
    bodyLarge = TextStyle(fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = 0.sp),
    bodyMedium = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, letterSpacing = 0.sp),
    bodySmall = TextStyle(fontSize = 13.sp, lineHeight = 18.sp, letterSpacing = 0.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 13.sp, lineHeight = 18.sp, letterSpacing = 0.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = 0.sp),
)

internal val ReaderShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

internal object ReaderDimens {
    // 页面、列表和工具区共同使用 4dp 基础节奏，避免同类控件各自形成一套疏密标准。 @author long
    val pageHorizontal = 16.dp
    val pageVertical = 16.dp
    val sectionGap = 24.dp
    val itemGap = 12.dp
    val topBarHeight = 72.dp
    val iconTouchTarget = 48.dp
    val iconBadge = 36.dp
    val compactIconBadge = 32.dp
    val readerTabVisualHeight = 36.dp
    val readerActionVisualSize = 32.dp
    val readerActionIconSize = 19.dp
    val listRowMinHeight = 56.dp
    val compactRowMinHeight = 52.dp
    val dialogFieldMinHeight = 56.dp
    // 首页来源统一按可读摘要和稳定触控目标取行高，避免 ZIP/Git 与文件目录入口密度不一致。 @author long
    val homePrimarySourceHeight = 56.dp
    val settingsPreviewMaxHeight = 248.dp
}
