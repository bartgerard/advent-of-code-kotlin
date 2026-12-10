package aock2026

import shared.algorithm.unionfind.UnionFind
import shared.geometry2d.Point2dInt
import shared.grid2d.CharGrid
import shared.spatial.Direction
import shared.spatial.Direction.EAST
import shared.spatial.Direction.NORTH
import shared.spatial.Direction.SOUTH
import shared.spatial.Direction.WEST


data class Year2026Day09(
    private val grid: CharGrid,
) {
    companion object {
        const val OBSTRUCTION = '#'
        const val DAMAGED_TRACE = '.'
    }

    constructor(input: String) : this(CharGrid(input))

    fun partOne() = deduceTraces()
        .also { println(print(it)) }
        .entries
        .filter { (_, candidates) -> candidates.size == 1 }
        .sumOf { (point, candidates) -> candidates.single().printTime * positionFactor(point) }


    fun partTwo() = deduceLoop()
        .entries
        .sumOf { (point, candidates) -> candidates.single().printTime * positionFactor(point) }

    private fun print(
        candidates: Map<Point2dInt, Set<Trace>>
    ) = grid.grid().indices.joinToString("\n") { y ->
        grid.grid()[y].indices.joinToString("") { x ->
            val traces = candidates[Point2dInt(x, y)]
            when {
                traces == null -> OBSTRUCTION
                traces.isEmpty() -> '?'
                traces.size == 1 -> traces.single().symbol
                else -> DAMAGED_TRACE
            }.toString()
        }
    }

    private fun positionFactor(point: Point2dInt) = 1L + point.y + 1000L * point.x

    private fun initialCandidates(): Map<Point2dInt, Set<Trace>> = grid.points()
        .filter { grid.at(it) != OBSTRUCTION }
        .associateWith { point ->
            when (val tile = grid.at(point)) {
                DAMAGED_TRACE -> Trace.entries.toSet()
                else -> setOf(Trace.parse(tile))
            }
        }

    private fun deduceTraces(
        start: Map<Point2dInt, Set<Trace>> = initialCandidates(),
    ): Map<Point2dInt, Set<Trace>> {
        val candidates = start.toMutableMap()

        val queue = ArrayDeque(candidates.keys)
        val queued = candidates.keys.toMutableSet()

        while (queue.isNotEmpty()) {
            val point = queue.removeFirst()
            queued -= point

            val current = candidates.getValue(point)
            val consistent = current
                .filter { trace -> isConsistent(point, trace, candidates) }
                .toSet()

            if (consistent.size < current.size) {
                candidates[point] = consistent
                for (neighbour in point + Direction.CARDINAL_DIRECTIONS) {
                    if (neighbour in candidates && queued.add(neighbour)) {
                        queue.addLast(neighbour)
                    }
                }
            }
        }

        return candidates
    }

    private fun deduceLoop() = generateSequence(deduceTraces()) { candidates -> deduceTraces(deduceFromLoop(candidates)) }
        .zipWithNext()
        .first { (previous, next) -> previous == next }
        .first

    private fun deduceFromLoop(
        candidates: Map<Point2dInt, Set<Trace>>
    ): Map<Point2dInt, Set<Trace>> {
        val paths = UnionFind(candidates.keys) // I found a case for it! :-)
        candidates.keys
            .flatMap { point -> certainConnections(point, candidates).map { point to point + it } }
            .forEach { (point, neighbour) -> paths.union(point, neighbour) }

        return candidates.mapValues { (point, traces) ->
            if (traces.size < 2) {
                traces
            } else {
                traces.filterNot { closesLoopTooEarly(point, it, candidates, paths) }
                    .toSet()
            }
        }
    }

    private fun certainConnections(
        point: Point2dInt,
        candidates: Map<Point2dInt, Set<Trace>>
    ) = Direction.CARDINAL_DIRECTIONS.filter { direction ->
        candidates.getValue(point)
            .let { traces -> traces.isNotEmpty() && traces.all { it.connects(direction) } }
    }

    private fun closesLoopTooEarly(
        point: Point2dInt,
        trace: Trace,
        candidates: Map<Point2dInt, Set<Trace>>,
        paths: UnionFind<Point2dInt>,
    ): Boolean {
        val newNeighbours = (trace.connections - certainConnections(point, candidates)
            .toSet())
            .map { point + it }

        val (from, to) = when (newNeighbours.size) {
            1 -> point to newNeighbours.single()
            2 -> newNeighbours[0] to newNeighbours[1]
            else -> return false
        }

        return paths.connected(from, to)
                && paths.sizeOf(from) < candidates.size
    }

    private fun isConsistent(
        point: Point2dInt,
        trace: Trace,
        candidates: Map<Point2dInt, Set<Trace>>,
    ) = Direction.CARDINAL_DIRECTIONS
        .all { direction ->
            val required = trace.connects(direction)

            candidates[point + direction]
                ?.any { it.connects(direction.inverse()) == required }
                ?: !required // edge of the board or an obstruction
        }
}

private enum class Trace(
    val symbol: Char,
    val printTime: Long,
    val connections: Set<Direction>,
) {
    VERTICAL('|', 2, setOf(NORTH, SOUTH)),
    HORIZONTAL('-', 3, setOf(WEST, EAST)),
    SOUTH_EAST('F', 5, setOf(SOUTH, EAST)),
    SOUTH_WEST('7', 7, setOf(SOUTH, WEST)),
    NORTH_EAST('L', 11, setOf(NORTH, EAST)),
    NORTH_WEST('J', 13, setOf(NORTH, WEST));

    fun connects(direction: Direction) = direction in connections

    companion object {
        fun parse(symbol: Char) = entries.first { it.symbol == symbol }
    }
}
