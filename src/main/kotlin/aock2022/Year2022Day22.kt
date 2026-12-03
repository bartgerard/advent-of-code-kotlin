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
    private val path: List<Instruction>,
) {
    constructor(input: String) : this(input.splitByEmptyLine())

    private constructor(parts: List<String>) : this(
        CharGrid.padded(
            parts[0],
            VOID
        ),
        "\\d+|[LR]".toRegex()
            .findAll(parts[1])
            .map { Instruction.parse(it.value) }
            .toList(),
    )

    fun partOne() = follow { pose ->
        pose.copy(position = board.findFirstWrappingInDirection(pose.position, pose.facing) { it != VOID })
    }

    fun partTwo() = 0L

    private fun follow(
        step: (Pose) -> Pose
    ): Long {
        // leftmost open tile of the top row of tiles
        val start = Pose(
            Point2dInt(board.firstRow().indexOf(OPEN), 0),
            Direction.EAST
        )

        return path
            .fold(start) { pose, instruction ->
                when (instruction) {
                    is Instruction.Rotate -> pose.rotate(instruction.turn)
                    is Instruction.Forward -> forward(pose, instruction.steps, step)
                }
            }
            .password()
    }

    private fun forward(
        start: Pose,
        steps: Int,
        step: (Pose) -> Pose,
    ): Pose = generateSequence(start, step)
        .take(steps + 1)
        .takeWhile { board.at(it.position) != WALL }
        .last()

    sealed interface Instruction {
        data class Forward(val steps: Int) : Instruction
        data class Rotate(val turn: Turn) : Instruction

        companion object {
            fun parse(value: String): Instruction = value.toIntOrNull()
                ?.let(::Forward)
                ?: Rotate(Turn.parse(value.single()))
        }
    }
}

private data class Pose(
    val position: Point2dInt,
    val facing: Direction,
) {
    fun rotate(turn: Turn) = copy(facing = facing.rotate(turn))

    fun password() = 1000L * (position.y + 1) + 4L * (position.x + 1) + FACINGS.indexOf(facing)
}
