package cardgames.core.model.decks

import cardgames.core.model.Card
import cardgames.core.model.Deck
import cardgames.core.model.JokerColor
import cardgames.core.model.Rank
import cardgames.core.model.Suit

private val ALL_RANKS = Rank.entries
private val STANDARD_CARDS = Suit.entries.flatMap { suit -> ALL_RANKS.map { rank -> Card.Standard(suit, rank) } }

/** 52 cards — full French deck (A, 2–10, J, Q, K × 4 suits) */
class FrenchDeck52 : Deck() {
    override val cards: List<Card> = STANDARD_CARDS
}

/** 54 cards — full French deck + RED and BLACK jokers */
class FrenchDeck54 : Deck() {
    override val cards: List<Card> = STANDARD_CARDS +
        listOf(Card.Joker(JokerColor.RED), Card.Joker(JokerColor.BLACK))
}

/** 36 cards — ranks 6 through A (used in some regional games) */
class FrenchDeck36 : Deck() {
    override val cards: List<Card> = Suit.entries.flatMap { suit ->
        listOf(Rank.SIX, Rank.SEVEN, Rank.EIGHT, Rank.NINE, Rank.TEN,
               Rank.JACK, Rank.QUEEN, Rank.KING, Rank.ACE)
            .map { rank -> Card.Standard(suit, rank) }
    }
}

/** 32 cards — ranks 7 through A (Belote, Piquet) */
class FrenchDeck32 : Deck() {
    override val cards: List<Card> = Suit.entries.flatMap { suit ->
        listOf(Rank.SEVEN, Rank.EIGHT, Rank.NINE, Rank.TEN,
               Rank.JACK, Rank.QUEEN, Rank.KING, Rank.ACE)
            .map { rank -> Card.Standard(suit, rank) }
    }
}
