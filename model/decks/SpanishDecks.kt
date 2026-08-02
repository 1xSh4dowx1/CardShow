package cardgames.core.model.decks

import cardgames.core.model.Card
import cardgames.core.model.Deck
import cardgames.core.model.Rank
import cardgames.core.model.Suit

// Suits map to Portuguese names: CLUBS=Paus, DIAMONDS=Ouros, HEARTS=Copas, SPADES=Espadas

/** 40 cards — A, 2–7, J, Q, K (no 8, 9, 10). Standard Portuguese/Spanish deck. */
class SpanishDeck40 : Deck() {
    override val cards: List<Card> = Suit.entries.flatMap { suit ->
        listOf(Rank.ACE, Rank.TWO, Rank.THREE, Rank.FOUR, Rank.FIVE,
               Rank.SIX, Rank.SEVEN, Rank.JACK, Rank.QUEEN, Rank.KING)
            .map { rank -> Card.Standard(suit, rank) }
    }
}

/** 48 cards — A, 2–9, J, Q, K (no 10). Used in some variants. */
class SpanishDeck48 : Deck() {
    override val cards: List<Card> = Suit.entries.flatMap { suit ->
        listOf(Rank.ACE, Rank.TWO, Rank.THREE, Rank.FOUR, Rank.FIVE,
               Rank.SIX, Rank.SEVEN, Rank.EIGHT, Rank.NINE,
               Rank.JACK, Rank.QUEEN, Rank.KING)
            .map { rank -> Card.Standard(suit, rank) }
    }
}
