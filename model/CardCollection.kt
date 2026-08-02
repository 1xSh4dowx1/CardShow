package cardgames.core.model

abstract class CardCollection {
    abstract val cards: List<Card>

    val size: Int get() = cards.size
    val isEmpty: Boolean get() = cards.isEmpty()

    operator fun contains(card: Card) = card in cards

    fun filterSuit(suit: Suit): List<Card.Standard> =
        cards.filterIsInstance<Card.Standard>().filter { it.suit == suit }

    fun filterRank(rank: Rank): List<Card.Standard> =
        cards.filterIsInstance<Card.Standard>().filter { it.rank == rank }

    fun highest(comparator: CardComparator): Card.Standard? =
        cards.filterIsInstance<Card.Standard>().maxWithOrNull(comparator)

    fun lowest(comparator: CardComparator): Card.Standard? =
        cards.filterIsInstance<Card.Standard>().minWithOrNull(comparator)
}
