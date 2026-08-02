package cardgames.core.model

enum class Suit { CLUBS, DIAMONDS, HEARTS, SPADES }

enum class Rank { ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING }

enum class JokerColor { RED, BLACK }

sealed class Card {
    data class Standard(val suit: Suit, val rank: Rank) : Card()
    data class Joker(val color: JokerColor) : Card()
}
