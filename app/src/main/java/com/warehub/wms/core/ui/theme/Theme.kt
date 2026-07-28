package com.warehub.wms.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val WmsColorScheme = lightColorScheme(
    primary             = WareHubNavy,
    onPrimary           = White,
    primaryContainer    = WareHubBlueSurf,
    onPrimaryContainer  = WareHubNavy,

    secondary           = WareHubBlue,
    onSecondary         = White,
    secondaryContainer  = WareHubBlueSurf,
    onSecondaryContainer = WareHubBlue,

    background          = WareHubBg,
    onBackground        = WareHubTextPrimary,

    surface             = WareHubSurface,
    onSurface           = WareHubTextPrimary,
    surfaceVariant      = WareHubBlueSurf,
    onSurfaceVariant    = WareHubTextSecondary,

    outline             = WareHubBorder,
    outlineVariant      = WareHubBorderMid,

    error               = WareHubRed,
    onError             = White,
    errorContainer      = WareHubRedSurf,
    onErrorContainer    = WareHubRedDark,
)

@Composable
fun WmsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WmsColorScheme,
        typography  = WmsTypography,
        content     = content,
    )
}
