package com.github.iselgt.ui.components.card

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.TextUnit
import cardgames.core.model.Suit

fun Suit.unicode(): String = when (this) {
    Suit.SPADES     -> "♠"
    Suit.HEARTS     -> "♥"
    Suit.DIAMONDS   -> "♦"
    Suit.CLUBS      -> "♣"
}

fun Suit.color(style: CardStyle): Color = when (this) {
    Suit.HEARTS, Suit.DIAMONDS -> style.colors.redSuitColor
    Suit.SPADES, Suit.CLUBS -> style.colors.blackSuitColor
}

@Composable
fun SuitSymbol(
    suit: Suit,
    style: CardStyle,
    fontSize: TextUnit,
    inverted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Text(
        text = suit.unicode(),
        color = suit.color(style),
        fontSize = fontSize,
        lineHeight = fontSize,
        style = TextStyle(
            lineHeightStyle = LineHeightStyle(
                alignment = LineHeightStyle.Alignment.Center,
                trim = LineHeightStyle.Trim.Both
            )
        ),
        modifier = modifier.then(if (inverted) Modifier.rotate(180f) else Modifier)
    )
}
