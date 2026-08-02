package com.github.iselgt.ui.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

@Composable
fun Paper(
    style: CardStyle,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit = {}
) {
    val shape = RoundedCornerShape(style.metrics.cornerRadius)
    Box(
        modifier = modifier
            .requiredSize(style.metrics.cardWidth, style.metrics.cardHeight)
            .clip(shape)
            .background(style.colors.paperColor)
            .border(style.metrics.borderWidth, style.colors.borderColor, shape),
        content = content
    )
}
