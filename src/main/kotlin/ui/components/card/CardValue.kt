package com.github.iselgt.ui.components.card

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import cardgames.core.model.Rank
import cardgames.core.model.Suit

// --- Pip layout data ---

data class PipPosition(
    val xFraction: Float,
    val yFraction: Float,
    val inverted: Boolean = false
)

private fun pip(x: Float, y: Float, inv: Boolean = false) = PipPosition(x, y, inv)

private const val PL  = 0.25f
private const val PC  = 0.50f
private const val PR  = 0.75f
private const val PT  = 0.15f
private const val PTU = 0.27f
private const val PU  = 0.35f
private const val PM  = 0.50f
private const val PLo = 0.65f
private const val PLB = 0.73f
private const val PB  = 0.85f

val Rank.pipPositions: List<PipPosition> get() = when (this) {
    Rank.ACE   -> emptyList()
    Rank.TWO   -> listOf(pip(PC, PT), pip(PC, PB, inv = true))
    Rank.THREE -> listOf(pip(PC, PT), pip(PC, PM), pip(PC, PB, inv = true))
    Rank.FOUR  -> listOf(pip(PL, PT), pip(PR, PT), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.FIVE  -> listOf(pip(PL, PT), pip(PR, PT), pip(PC, PM), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.SIX   -> listOf(pip(PL, PT), pip(PR, PT), pip(PL, PM), pip(PR, PM), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.SEVEN -> listOf(pip(PL, PT), pip(PR, PT), pip(PC, PTU), pip(PL, PM), pip(PR, PM), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.EIGHT -> listOf(pip(PL, PT), pip(PR, PT), pip(PC, PTU), pip(PL, PM), pip(PR, PM), pip(PC, PLB, inv = true), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.NINE  -> listOf(pip(PL, PT), pip(PR, PT), pip(PL, PU), pip(PR, PU), pip(PC, PM), pip(PL, PLo, inv = true), pip(PR, PLo, inv = true), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.TEN   -> listOf(pip(PL, PT), pip(PR, PT), pip(PC, PTU), pip(PL, PU), pip(PR, PU), pip(PL, PLo, inv = true), pip(PR, PLo, inv = true), pip(PC, PLB, inv = true), pip(PL, PB, inv = true), pip(PR, PB, inv = true))
    Rank.JACK, Rank.QUEEN, Rank.KING -> emptyList()
}

fun Rank.toDisplay(): String = when (this) {
    Rank.ACE   -> "A"
    Rank.TWO   -> "2"
    Rank.THREE -> "3"
    Rank.FOUR  -> "4"
    Rank.FIVE  -> "5"
    Rank.SIX   -> "6"
    Rank.SEVEN -> "7"
    Rank.EIGHT -> "8"
    Rank.NINE  -> "9"
    Rank.TEN   -> "10"
    Rank.JACK  -> "J"
    Rank.QUEEN -> "Q"
    Rank.KING  -> "K"
}

// --- Composables ---

@Composable
fun CardValue(
    rank: Rank,
    suit: Suit,
    style: CardStyle,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        when (rank) {
            Rank.ACE -> AcePip(suit, style)
            else     -> PipGrid(suit, rank.pipPositions, style)
        }
    }
}

@Composable
private fun AcePip(suit: Suit, style: CardStyle) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        SuitSymbol(suit = suit, style = style, fontSize = style.metrics.aceFontSize)
    }
}

@Composable
private fun PipGrid(suit: Suit, positions: List<PipPosition>, style: CardStyle) {
    Layout(
        modifier = Modifier.fillMaxSize(),
        content = {
            positions.forEach { pos ->
                SuitSymbol(
                    suit = suit,
                    style = style,
                    fontSize = style.metrics.pipFontSize,
                    inverted = pos.inverted
                )
            }
        }
    ) { measurables, constraints ->
        val places = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }
        layout(constraints.maxWidth, constraints.maxHeight) {
            positions.forEachIndexed { i, pos ->
                val p = places[i]
                p.placeRelative(
                    x = (constraints.maxWidth  * pos.xFraction - p.width  / 2f).toInt(),
                    y = (constraints.maxHeight * pos.yFraction - p.height / 2f).toInt()
                )
            }
        }
    }
}
