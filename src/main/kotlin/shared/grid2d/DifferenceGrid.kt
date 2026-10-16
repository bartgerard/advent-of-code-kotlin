package shared.grid2d

import shared.geometry2d.Dimension2d

data class DifferenceGrid(
    val grid: List<MutableList<Long>>
) : Grid<Long> {
    constructor(size: Int) : this(MutableList(size) { MutableList(size) { 0L } })

    override fun grid(): List<List<Long>> = grid

    // computed once: contains() calls dimension() for every lookup
    private val dimension = Dimension2d(grid.firstOrNull()?.size ?: 0, grid.size)

    override fun dimension(): Dimension2d = dimension
}