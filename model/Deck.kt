package cardgames.core.model

abstract class Deck : CardCollection() {

    fun shuffled(): List<Card> = cards.shuffled()

    fun draw(): Pair<Card, List<Card>> {
        check(cards.isNotEmpty()) { "Cannot draw from an empty deck" }
        return cards.first() to cards.drop(1)
    }

    fun draw(n: Int): Pair<List<Card>, List<Card>> {
        check(cards.size >= n) { "Not enough cards to draw $n" }
        return cards.take(n) to cards.drop(n)
    }

    fun peek(): Card? = cards.firstOrNull()

    fun remainingCards(): Int = size

    // Shuffles and distributes cards round-robin
    fun deal(numPlayers: Int): List<List<Card>> {
        val shuffled = cards.shuffled()
        val hands = List(numPlayers) { mutableListOf<Card>() }
        shuffled.forEachIndexed { i, card -> hands[i % numPlayers].add(card) }
        return hands.map { it.toList() }
    }
}
