package aock2022

import shared.geometry2d.Point2dInt
import shared.geometry2d.Vector2dInt

data class Year2022Day17(
    private val jets: List<Int>
) {
    constructor(input: String) : this(
        input.trim()
            .map {
                if (it == '<') {
                    -1
                } else {
                    1
                }
            }
    )

    fun partOne() = PyroclasticChamber(jets)
        .dropRocks(2022)
        .height

    fun partTwo() = PyroclasticChamber(jets)
        .dropRocks(1000000000000)
        .height
}

class PyroclasticChamber(
    private val jets: List<Int>
) {
    companion object {
        const val WIDTH = 7
        const val SPAWN_DISTANCE_FROM_LEFT_WALL = 2
        const val SPAWN_GAP_ABOVE_TOWER = 3

        private val FALL = Vector2dInt(0, -1)

        private val ROCK_SHAPES = """
            ####

            .#.
            ###
            .#.

            ..#
            ..#
            ###

            #
            #
            #
            #

            ##
            ##
        """.trimIndent()

        val ROCKS: List<Set<Point2dInt>> = ROCK_SHAPES
            .split("\n\n")
            .map { parseRock(it) }

        fun parseRock(shape: String): Set<Point2dInt> = shape.lines()
            .reversed()
            .flatMapIndexed { y, row ->
                row.mapIndexedNotNull { x, c ->
                    if (c == '#') {
                        Point2dInt(x, y)
                    } else {
                        null
                    }
                }
            }
            .toSet()
    }

    private data class ChamberState(
        val nextRockIndex: Int,
        val nextJetIndex: Int,
        val columnDepthsBelowTop: List<Int>
    )

    private data class Snapshot(
        val rocksDropped: Long,
        val towerHeight: Int
    )

    private data class Cycle(
        val start: Snapshot,
        val end: Snapshot
    ) {
        val rocks = end.rocksDropped - start.rocksDropped
        val heightGain = end.towerHeight - start.towerHeight
    }

    private val settled = mutableSetOf<Point2dInt>()
    private val columnHeights = IntArray(WIDTH)
    private var rockIndex = 0
    private var jetIndex = 0
    private var simulatedHeight = 0
    private var skippedHeight = 0L

    val height: Long
        get() = simulatedHeight + skippedHeight

    fun dropRocks(count: Long) = apply {
        val cycle = dropRocksUntilTowerRepeats(count) ?: return@apply

        val rocksLeft = count - cycle.end.rocksDropped
        skipRepetitions(cycle, rocksLeft / cycle.rocks)
        repeat((rocksLeft % cycle.rocks).toInt()) { dropRock() }
    }

    private fun dropRocksUntilTowerRepeats(maxRocks: Long): Cycle? {
        val firstSeen = mutableMapOf<ChamberState, Snapshot>()

        for (rocksDropped in 1..maxRocks) {
            dropRock()
            val now = Snapshot(rocksDropped, simulatedHeight)
            val earlier = firstSeen.putIfAbsent(currentState(), now)
            if (earlier != null) {
                return Cycle(earlier, now)
            }
        }
        return null
    }

    private fun skipRepetitions(
        cycle: Cycle,
        repetitions: Long
    ) {
        skippedHeight += repetitions * cycle.heightGain
    }

    private fun currentState() = ChamberState(
        rockIndex,
        jetIndex,
        columnDepthsBelowTop()
    )

    private fun columnDepthsBelowTop() = columnHeights.map { simulatedHeight - it }

    fun dropRock() = settle(fallUntilLanded(spawnNextRock()))

    private fun spawnNextRock(): List<Point2dInt> {
        val shape = ROCKS[rockIndex]
        rockIndex = (rockIndex + 1) % ROCKS.size
        return shape.movedBy(Vector2dInt(SPAWN_DISTANCE_FROM_LEFT_WALL, simulatedHeight + SPAWN_GAP_ABOVE_TOWER))
    }

    private tailrec fun fallUntilLanded(
        rock: List<Point2dInt>
    ): List<Point2dInt> {
        val pushed = pushByNextJet(rock)
        val fallen = pushed.movedBy(FALL)
        return if (fits(fallen)) {
            fallUntilLanded(fallen)
        } else {
            pushed
        }
    }

    private fun pushByNextJet(
        rock: List<Point2dInt>
    ): List<Point2dInt> {
        val pushed = rock.movedBy(nextJet())
        return if (fits(pushed)) {
            pushed
        } else {
            rock
        }
    }

    private fun nextJet(): Vector2dInt {
        val jet = Vector2dInt(jets[jetIndex], 0)
        jetIndex = (jetIndex + 1) % jets.size
        return jet
    }

    private fun settle(
        rock: List<Point2dInt>
    ) {
        settled += rock
        rock.forEach { columnHeights[it.x] = maxOf(columnHeights[it.x], it.y + 1) }
        simulatedHeight = columnHeights.max()
    }

    private fun fits(
        rock: List<Point2dInt>
    ) = rock.all { isBetweenWalls(it) && isAboveFloor(it) && isEmpty(it) }

    private fun isBetweenWalls(cell: Point2dInt) = cell.x in 0 until WIDTH

    private fun isAboveFloor(cell: Point2dInt) = cell.y >= 0

    private fun isEmpty(cell: Point2dInt) = cell !in settled

    private fun Collection<Point2dInt>.movedBy(offset: Vector2dInt) = map { it + offset }

    override fun toString() = (simulatedHeight - 1 downTo 0).joinToString("\n", postfix = "\n+-------+") { y ->
        (0 until WIDTH).joinToString("", "|", "|") { x ->
            if (Point2dInt(x, y) in settled) {
                "#"
            } else {
                "."
            }
        }
    }
}
