package aock2026

import shared.algorithm.dijkstra.Dijkstra
import shared.geometry2d.Point2dInt
import shared.geometry2d.Vector2dInt
import shared.grid2d.CharGrid
import shared.productOf
import shared.splitByEmptyLine

data class Year2026Day10(
    private val grids: List<CharGrid>,
) {
    companion object {
        const val CRYSTAL = '#'
        const val ROBOT = '@'
        const val SHELTER = 'S'
    }

    constructor(input: String) : this(
        input.splitByEmptyLine()
            .map { CharGrid(it) }
    )

    // Attempt 1 while ignoring "Two robots may not simultaneously occupy the same path or shelter." seemed to work.
    // All robots areas seem to be isolated.
    fun partOne() = grids.productOf { grid -> fewestInstructions(grid) }

    fun partTwo() = grids.productOf { grid -> fewestBroadcasts(grid) }

    private fun fewestInstructions(grid: CharGrid) = grid.findAll(ROBOT)
        .sumOf { robot -> shortestPathToShelter(grid, robot) }

    private fun shortestPathToShelter(
        grid: CharGrid,
        robot: Point2dInt
    ) = Dijkstra.findShortestPath(
        robot,
        { grid.at(it) == SHELTER },
        { _, current ->
            current.neighbours()
                .filter { grid.contains(it) }
                .filter { grid.at(it) != CRYSTAL }
        }
    ).cost()

    private fun fewestBroadcasts(
        grid: CharGrid
    ): Long {
        val distanceToShelter = grid.findAll { it != CRYSTAL }
            .associateWith { shortestPathToShelter(grid, it) } // this can probably be improved using distances calculated and stored in Path.
        // estimate == the farthest robot's distance to a shelter
        val estimate = { robots: List<Point2dInt> -> robots.maxOf { distanceToShelter.getValue(it) } }

        val start = grid.findAll(ROBOT)
        val end = grid.findAll(SHELTER).toSet()

        return Dijkstra.findShortestPath(
            start,
            { robots -> end.containsAll(robots) },
            { _, robots ->
                Vector2dInt.ORTHOGONAL_ADJACENT.map { direction ->
                    robots.map { robot -> move(grid, robot, direction) }
                }
            },
            { current, next -> 1 + estimate(next) - estimate(current) }
        ).cost() + estimate(start)
    }

    private fun move(
        grid: CharGrid,
        robot: Point2dInt,
        direction: Vector2dInt
    ) = (robot + direction)
        .takeIf { grid.contains(it) && grid.at(it) != CRYSTAL }
        ?: robot
}
