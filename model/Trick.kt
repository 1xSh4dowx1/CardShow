package cardgames.core.model

data class Trick(val plays: List<Pair<Int, Card.Standard>> = emptyList()) {

    fun leadSuit(): Suit? = plays.firstOrNull()?.second?.suit

    fun isComplete(numPlayers: Int) = plays.size == numPlayers

    fun cards(): List<Card.Standard> = plays.map { it.second }

    fun winner(comparator: CardComparator): Int {
        val lead = leadSuit() ?: return plays.first().first
        return plays
            .filter { it.second.suit == lead }
            .maxWithOrNull { a, b -> comparator.compare(a.second, b.second) }!!
            .first
    }
}
