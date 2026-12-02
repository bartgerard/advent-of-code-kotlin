package aock2022

import shared.geometry2d.Point2dInt
import shared.geometry2d.Vector2dInt
import shared.grid2d.CharGrid
import shared.grid2d.rowIndices

private const val WALL = '#'
private const val CLEAR = '.'

private val BLIZZARDS = mapOf(
    '^' to Vector2dInt.NORTH,
    '>' to Vector2dInt.EAST,
    'v' to Vector2dInt.SOUTH,
    '<' to Vector2dInt.WEST,
)

private val MOVES = Vector2dInt.ORTHOGONAL_ADJACENT + Vector2dInt.ZERO

data class Year2022Day24(
    private val valley: CharGrid,
) {
    constructor(input: String) : this(CharGrid(input))

    private val width = valley.dimension().width - 2
    private val height = valley.dimension().height - 2
    private val start = Point2dInt(valley.firstRow().indexOf(CLEAR), valley.rowIndices().first)
    private val end = Point2dInt(valley.lastRow().indexOf(CLEAR), valley.rowIndices().last)

    fun partOne() = fewestMinutes(setOf(start), end, 0)

    fun partTwo() = listOf(start, end, start, end)
        .zipWithNext()
        .fold(0L) { minute, (from, to) -> fewestMinutes(setOf(from), to, minute) }

    private tailrec fun fewestMinutes(
        expedition: Set<Point2dInt>,
        goal: Point2dInt,
        minute: Long,
    ): Long {
        if (goal in expedition) {
            return minute
        }

        val next = expedition
            .flatMap { position -> MOVES.map { position + it } }
            .filter { isSafe(it, minute + 1) }
            .toSet()

        return fewestMinutes(next, goal, minute + 1)
    }

    private fun isSafe(
        position: Point2dInt,
        minute: Long,
    ): Boolean {
        if (position == start || position == end) {
            return true
        }

        if (!valley.contains(position) || valley.at(position) == WALL) {
            return false
        }

        return BLIZZARDS.none { (blizzard, direction) -> valley.at(origin(position, direction, minute)) == blizzard }
    }

    // By calculating the origin of the specific kind of blizzard that could reach the currentPosition,
    // we prevent the need to calculate each individual blizzard.
    private fun origin(
        currentPosition: Point2dInt,
        blizzardDirection: Vector2dInt,
        minute: Long,
    ) = Point2dInt(
        x = ((currentPosition.x - 1 - blizzardDirection.x * minute).mod(width)) + 1,  // Ignoring the borders (#) -> #...# -> ... + 1
        y = ((currentPosition.y - 1 - blizzardDirection.y * minute).mod(height)) + 1,
    )
}
