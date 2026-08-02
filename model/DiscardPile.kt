package cardgames.core.model

data class DiscardPile(override val cards: List<Card> = emptyList()) : CardCollection() {

    fun discard(card: Card): DiscardPile = copy(cards = listOf(card) + cards)

    fun discardAll(newCards: List<Card>): DiscardPile = copy(cards = newCards + cards)

    fun peekTop(): Card? = cards.firstOrNull()

    fun clear(): DiscardPile = DiscardPile()
}
