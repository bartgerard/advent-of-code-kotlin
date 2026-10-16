package shared.algorithm.bfs

/**
 * Breadth-first search for unweighted graphs: every step costs 1. Use Dijkstra when steps have different costs.
 */
object BreadthFirstSearch {
    /**
     * The number of steps from [start] to every reachable vertex, iterating in visiting (= distance) order.
     */
    @JvmStatic
    fun <E> distances(
        start: E,
        neighbors: (E) -> Iterable<E>,
    ): Map<E, Int> {
        val distances = linkedMapOf(start to 0)
        val nextVertices = ArrayDeque(listOf(start))

        while (nextVertices.isNotEmpty()) {
            val current = nextVertices.removeFirst()
            val distance = distances.getValue(current) + 1

            for (next in neighbors(current)) {
                if (next !in distances) {
                    distances[next] = distance
                    nextVertices += next
                }
            }
        }

        return distances
    }

    /**
     * The number of steps from [start] to the nearest vertex matching [isEnd], or null when none is reachable.
     */
    @JvmStatic
    fun <E> shortestDistance(
        start: E,
        isEnd: (E) -> Boolean,
        neighbors: (E) -> Iterable<E>,
    ): Int? {
        val distances = hashMapOf(start to 0)
        val nextVertices = ArrayDeque(listOf(start))

        while (nextVertices.isNotEmpty()) {
            val current = nextVertices.removeFirst()
            val distance = distances.getValue(current)

            if (isEnd(current)) {
                return distance
            }

            for (next in neighbors(current)) {
                if (next !in distances) {
                    distances[next] = distance + 1
                    nextVertices += next
                }
            }
        }

        return null
    }

    /**
     * Every vertex reachable from [start] (flood fill), in visiting order.
     */
    @JvmStatic
    fun <E> reachable(
        start: E,
        neighbors: (E) -> Iterable<E>,
    ): Set<E> = distances(start, neighbors).keys
}
