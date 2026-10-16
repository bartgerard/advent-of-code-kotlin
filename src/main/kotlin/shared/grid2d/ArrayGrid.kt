package shared.grid2d

import shared.geometry2d.Dimension2d
import shared.geometry2d.Point2dInt

/**
 * A general purpose mutable grid of any value type, e.g. ArrayGrid(dimension, false) for lights that are on or off.
 */
class ArrayGrid<T>(
    private val grid: List<MutableList<T>>,
) : MutableGrid<T> {
    constructor(
        dimension: Dimension2d,
        defaultValue: T,
    ) : this(List(dimension.height) { MutableList(dimension.width) { defaultValue } })

    // computed once
    private val dimension = Dimension2d(grid.firstOrNull()?.size ?: 0, grid.size)

    override fun grid(): List<List<T>> = grid

    override fun dimension(): Dimension2d = dimension

    override fun set(point: Point2dInt, value: T) {
        grid[point.y][point.x] = value
    }

    override fun toString() = grid.joinToString("\n") { it.joinToString("") }
}
