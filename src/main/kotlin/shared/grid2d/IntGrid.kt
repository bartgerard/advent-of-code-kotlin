package shared.grid2d

import shared.geometry2d.Dimension2d
import shared.geometry2d.Point2dInt
import shared.sanitize

data class IntGrid(
    val grid: List<MutableList<Int>>
) : MutableGrid<Int> {

    constructor(input: String) : this(
        input.sanitize().lines()
            .map { line -> line.asSequence().map { it.digitToInt() }.toMutableList() }
            .toMutableList()
    )

    override fun grid(): List<List<Int>> = grid

    // computed once: contains() calls dimension() for every lookup
    private val dimension = Dimension2d(grid.firstOrNull()?.size ?: 0, grid.size)

    override fun dimension(): Dimension2d = dimension

    override fun set(point: Point2dInt, value: Int) {
        grid[point.y][point.x] = value
    }

    operator fun plusAssign(increment: Int) = points().forEach { point ->
        grid[point.y][point.x] += increment
    }

    override fun toString() = grid.joinToString("\n") { it.joinToString("\t") }
}