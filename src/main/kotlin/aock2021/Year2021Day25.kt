package aock2021

import shared.geometry2d.Dimension2d
import shared.geometry2d.Point2dInt
import shared.grid2d.CharGrid

data class Year2021Day25(
    private val seafloor: Seafloor,
) {
    constructor(input: String) : this(Seafloor(CharGrid(input)))

    fun partOne(): Long = generateSequence(seafloor) { it.step() }
        .zipWithNext()
        .indexOfFirst { (before, after) -> before == after }
        .plus(1)
        .toLong()

    fun partTwo(): Long = 0L

    data class Seafloor(
        private val dimension: Dimension2d,
        private val east: Set<Point2dInt>,
        private val south: Set<Point2dInt>,
    ) {
        constructor(grid: CharGrid) : this(
            dimension = grid.dimension(),
            east = grid.findAll('>').toSet(),
            south = grid.findAll('v').toSet(),
        )

        fun step(): Seafloor = moveEast().moveSouth()

        private fun moveEast(): Seafloor = copy(
            east = move(east) { Point2dInt((it.x + 1) % dimension.width, it.y) },
        )

        private fun moveSouth(): Seafloor = copy(
            south = move(south) { Point2dInt(it.x, (it.y + 1) % dimension.height) },
        )

        private fun move(
            herd: Set<Point2dInt>,
            next: (Point2dInt) -> Point2dInt,
        ): Set<Point2dInt> = herd
            .map { position -> next(position).takeIf { it.isFree() } ?: position }
            .toSet()

        private fun Point2dInt.isFree(): Boolean = this !in east && this !in south
    }
}
