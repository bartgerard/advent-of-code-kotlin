package aock2026

import shared.algorithm.dijkstra.Dijkstra
import shared.geometry2d.Point2dInt
import shared.grid2d.CharGrid
import shared.productOf
import shared.splitByEmptyLine

data class Year2026Day10(
    private val grids: List<CharGrid>,
) {
    companion object {
        const val CRYSTALS = '#'
        const val ROBOTS = '@'
        const val SHELTERS = 'S'
    }

    constructor(input: String) : this(
        input.splitByEmptyLine()
            .map { CharGrid(it) }
    )

    fun partOne() = grids.productOf { grid -> fewestInstructions(grid) }

    fun partTwo() = 0L

    private fun fewestInstructions(grid: CharGrid) = grid.findAll(ROBOTS)
        .sumOf { robot -> shortestPathToShelter(grid, robot) }

    private fun shortestPathToShelter(
        grid: CharGrid,
        robot: Point2dInt
    ) = Dijkstra.findShortestPath(
        robot,
        { grid.at(it) == SHELTERS },
        { _, current ->
            current.neighbours()
                .filter { grid.contains(it) }
                .filter { grid.at(it) != CRYSTALS }
        }
    ).cost()
}
