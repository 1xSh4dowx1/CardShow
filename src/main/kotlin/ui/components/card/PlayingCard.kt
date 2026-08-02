package com.github.iselgt.ui.components.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cardgames.core.model.Card
import cardgames.core.model.JokerColor
import cardgames.core.model.Rank
import cardgames.core.model.Suit

@Composable
fun PlayingCard(
    card: Card,
    style: CardStyle = ClassicCardStyle,
    modifier: Modifier = Modifier,
    faceRenderer: (@Composable (Rank, Suit) -> Unit)? = null,
    jokerRenderer: (@Composable (JokerColor) -> Unit)? = null
) {
    Paper(style = style, modifier = modifier) {
        when (card) {
            is Card.Standard -> StandardCard(card, style, faceRenderer)
            is Card.Joker    -> JokerCard(card, style, jokerRenderer)
        }
    }
}

@Composable
private fun StandardCard(
    card: Card.Standard,
    style: CardStyle,
    faceRenderer: (@Composable (Rank, Suit) -> Unit)?
) {
    when (card.rank) {
        Rank.JACK, Rank.QUEEN, Rank.KING ->
            if (faceRenderer != null)
                faceRenderer(card.rank, card.suit)
            else
                FaceCard(card.rank, card.suit, style)
        else ->
            Box(modifier = Modifier.fillMaxSize()) {
                CardCorner(
                    rank = card.rank,
                    suit = card.suit,
                    style = style,
                    modifier = Modifier.align(Alignment.TopStart).padding(3.dp)
                )
                CardCorner(
                    rank = card.rank,
                    suit = card.suit,
                    style = style,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(3.dp).rotate(180f)
                )
                CardValue(
                    rank = card.rank,
                    suit = card.suit,
                    style = style,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp, vertical = 22.dp)
                )
            }
    }
}

@Composable
private fun FaceCard(rank: Rank, suit: Suit, style: CardStyle) {
    Box(modifier = Modifier.fillMaxSize()) {
        CardCorner(
            rank = rank,
            suit = suit,
            style = style,
            modifier = Modifier.align(Alignment.TopStart).padding(3.dp)
        )
        CardCorner(
            rank = rank,
            suit = suit,
            style = style,
            modifier = Modifier.align(Alignment.BottomEnd).padding(3.dp).rotate(180f)
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = rank.faceDecor,
                color = suit.color(style),
                fontSize = style.metrics.faceSuitFontSize,
                lineHeight = style.metrics.faceSuitFontSize,
                fontFamily = FontFamily.Serif
            )
            Text(
                text = rank.toDisplay(),
                color = suit.color(style),
                fontSize = style.metrics.faceFontSize,
                fontWeight = FontWeight.Bold,
                lineHeight = style.metrics.faceFontSize,
                fontFamily = FontFamily.Serif
            )
            SuitSymbol(suit = suit, style = style, fontSize = style.metrics.faceSuitFontSize)
        }
    }
}

@Composable
private fun JokerCard(
    card: Card.Joker,
    style: CardStyle,
    jokerRenderer: (@Composable (JokerColor) -> Unit)?
) {
    if (jokerRenderer != null)
        jokerRenderer(card.color)
    else
        JokerContent(card, style)
}

@Composable
private fun JokerContent(card: Card.Joker, style: CardStyle) {
    val color = when (card.color) {
        JokerColor.RED   -> style.colors.redSuitColor
        JokerColor.BLACK -> style.colors.blackSuitColor
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "★",
            color = color,
            fontSize = style.metrics.cornerSuitFontSize,
            lineHeight = style.metrics.cornerSuitFontSize,
            modifier = Modifier.align(Alignment.TopStart).padding(5.dp)
        )
        Text(
            text = "★",
            color = color,
            fontSize = style.metrics.cornerSuitFontSize,
            lineHeight = style.metrics.cornerSuitFontSize,
            modifier = Modifier.align(Alignment.BottomEnd).padding(5.dp).rotate(180f)
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "✦ ✦ ✦", color = color, fontSize = 8.sp, lineHeight = 8.sp)
            Text(
                text = "★",
                color = color,
                fontSize = style.metrics.faceFontSize,
                lineHeight = style.metrics.faceFontSize
            )
            Text(
                text = "JOKER",
                color = color,
                fontSize = style.metrics.rankFontSize,
                fontWeight = FontWeight.Bold,
                lineHeight = style.metrics.rankFontSize
            )
            Text(text = "✦ ✦ ✦", color = color, fontSize = 8.sp, lineHeight = 8.sp)
        }
    }
}

// For PNG-based face cards: PlayingCard(card, faceRenderer = { r, s -> FaceImage(r, s) })
@Composable
fun FaceImage(rank: Rank, suit: Suit) {
    Image(
        painter = painterResource("face_${rank.imageKey}_${suit.imageKey}.png"),
        contentDescription = null,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.FillBounds
    )
}

// For PNG-based jokers: PlayingCard(card, jokerRenderer = { c -> JokerImage(c) })
@Composable
fun JokerImage(color: JokerColor) {
    val key = when (color) {
        JokerColor.RED   -> "red"
        JokerColor.BLACK -> "black"
    }
    Image(
        painter = painterResource("joker_$key.png"),
        contentDescription = null,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.FillBounds
    )
}

@Composable
private fun CardCorner(
    rank: Rank,
    suit: Suit,
    style: CardStyle,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = rank.toDisplay(),
            color = suit.color(style),
            fontSize = style.metrics.rankFontSize,
            fontWeight = FontWeight.Bold,
            lineHeight = style.metrics.rankFontSize
        )
        SuitSymbol(suit = suit, style = style, fontSize = style.metrics.cornerSuitFontSize)
    }
}

private val Rank.faceDecor: String get() = when (this) {
    Rank.JACK  -> "✦"
    Rank.QUEEN -> "♚"
    Rank.KING  -> "♛"
    else       -> ""
}

private val Rank.imageKey: String get() = when (this) {
    Rank.JACK  -> "j"
    Rank.QUEEN -> "q"
    Rank.KING  -> "k"
    else       -> error("imageKey not defined for $this")
}

private val Suit.imageKey: String get() = when (this) {
    Suit.SPADES   -> "spades"
    Suit.HEARTS   -> "hearts"
    Suit.DIAMONDS -> "diamonds"
    Suit.CLUBS    -> "clubs"
}
