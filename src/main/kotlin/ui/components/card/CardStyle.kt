package com.github.iselgt.ui.components.card

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

const val CARD_WIDTH: Int = 80
const val CARD_HEIGHT: Int = 120
const val BORDER_WIDTH: Int = 2
const val CORNER_RADIUS: Int = 8

data class CardColors(
    val paperColor: Color,
    val borderColor: Color,
    val redSuitColor: Color,
    val blackSuitColor: Color
)

val ClassicColors = CardColors(
    paperColor = Color.White,
    borderColor = Color.Gray,
    redSuitColor = Color.Red,
    blackSuitColor = Color.Black,
)

val DarkColors = CardColors(
    paperColor = Color(0xFF1E1E2E),
    borderColor = Color(0xFF585B70),
    redSuitColor = Color(0xFFF38BA8),
    blackSuitColor = Color(0xFFCDD6F4),
)

val VintageColors = CardColors(
    paperColor = Color(0xFFF2E4C4),
    borderColor = Color(0xFF6B4C11),
    redSuitColor = Color(0xFF8B1A1A),
    blackSuitColor = Color(0xFF1A0800),
)

data class CardMetrics(
    val cardWidth: Dp = CARD_WIDTH.dp,
    val cardHeight: Dp = CARD_HEIGHT.dp,
    val borderWidth: Dp = BORDER_WIDTH.dp,
    val cornerRadius: Dp = CORNER_RADIUS.dp,
    val rankFontSize: TextUnit = 13.sp,
    val cornerSuitFontSize: TextUnit = 11.sp,
    val pipFontSize: TextUnit = 16.sp,
    val aceFontSize: TextUnit = 36.sp,
    val faceFontSize: TextUnit = 32.sp,
    val faceSuitFontSize: TextUnit = 20.sp,
)

val AccessibleMetrics = CardMetrics(
    cardWidth = 120.dp,
    cardHeight = 180.dp,
    rankFontSize = 20.sp,
    cornerSuitFontSize = 17.sp,
    pipFontSize = 24.sp,
    aceFontSize = 54.sp,
    faceFontSize = 48.sp,
    faceSuitFontSize = 30.sp,
)

data class CardStyle(
    val metrics: CardMetrics = CardMetrics(),
    val colors: CardColors = ClassicColors,
)

val ClassicCardStyle = CardStyle()
