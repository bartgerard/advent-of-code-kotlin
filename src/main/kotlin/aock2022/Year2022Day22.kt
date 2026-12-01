package aock2022

import shared.geometry2d.Point2dInt
import shared.grid2d.CharGrid
import shared.grid2d.findFirstWrappingInDirection
import shared.spatial.Direction
import shared.spatial.Turn
import shared.splitByEmptyLine

private const val OPEN = '.'
private const val WALL = '#'
private const val VOID = ' '

// Facing is
// - 0 for right (>)
// - 1 for down (v)
// - 2 for left (<)
// - 3 for up (^).
private val FACINGS = listOf(
    Direction.EAST,
    Direction.SOUTH,
    Direction.WEST,
    Direction.NORTH
)

data class Year2022Day22(
    private val board: CharGrid,
    private val path: List<String>,
) {
    constructor(input: String) : this(input.splitByEmptyLine())

    private constructor(parts: List<String>) : this(
        CharGrid.padded(
            parts[0],
            VOID
        ),
        "\\d+|[LR]".toRegex()
            .findAll(parts[1])
            .map { it.value }
            .toList(),
    )

    fun partOne(): Long {
        // leftmost open tile of the top row of tiles
        var position = Point2dInt(board.firstRow().indexOf(OPEN), 0)
        var facing = Direction.EAST

        path.forEach { instruction ->
            val steps = instruction.toIntOrNull()

            if (steps == null) {
                facing = facing.rotate(Turn.parse(instruction.single()))
            } else {
                position = move(position, facing, steps)
            }
        }

        return 1000L * (position.y + 1) + 4L * (position.x + 1) + FACINGS.indexOf(facing)
    }

    fun partTwo() = 0L

    private fun move(
        start: Point2dInt,
        facing: Direction,
        steps: Int,
    ): Point2dInt {
        var position = start

        repeat(steps) {
            val next = wrap(position, facing)

            if (board.at(next) == WALL) {
                return position
            }

            position = next
        }

        return position
    }

    private fun wrap(
        position: Point2dInt,
        facing: Direction,
    ): Point2dInt = board.findFirstWrappingInDirection(position, facing) { it != VOID }
}
