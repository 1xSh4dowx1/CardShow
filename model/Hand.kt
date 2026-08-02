package cardgames.core.model

data class Hand(override val cards: List<Card.Standard> = emptyList()) : CardCollection() {

    fun add(card: Card.Standard): Hand = copy(cards = cards + card)

    fun remove(card: Card.Standard): Hand = copy(cards = cards - card)

    fun sort(comparator: CardComparator): Hand = copy(cards = cards.sortedWith(comparator))
}
