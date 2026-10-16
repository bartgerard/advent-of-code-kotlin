package aock2015

import shared.geometry2d.Dimension2d
import shared.grid2d.ArrayGrid
import shared.grid2d.MutableGrid
import shared.grid2d.count
import shared.grid2d.sumOf
import shared.grid2d.update
import shared.sanitize
import shared.toRectangle
import kotlin.math.max

data class Year2015Day06(
    private val instructions: List<String>
) {
    companion object {
        val DIMENSION = Dimension2d(1000, 1000)
    }

    constructor(input: String) : this(input.sanitize().lines())

    fun partOne() = ArrayGrid(DIMENSION, false)
        .also { grid -> instructions.forEach { switch(grid, it) } }
        .count { it }

    fun partTwo() = ArrayGrid(DIMENSION, 0)
        .also { grid -> instructions.forEach { adjustBrightness(grid, it) } }
        .sumOf { it } // intensity

    private fun switch(grid: MutableGrid<Boolean>, instruction: String) {
        val rectangle = instruction.toRectangle()

        if (instruction.startsWith("turn on")) {
            grid.update(rectangle) { true }
        } else if (instruction.startsWith("turn off")) {
            grid.update(rectangle) { false }
        } else if (instruction.startsWith("toggle")) {
            grid.update(rectangle, ::toggle)
        }
    }

    private fun toggle(previous: Boolean) = !previous

    private fun adjustBrightness(grid: MutableGrid<Int>, instruction: String) {
        val rectangle = instruction.toRectangle()

        if (instruction.startsWith("turn on")) {
            grid.update(rectangle) { increase(it, 1) }
        } else if (instruction.startsWith("turn off")) {
            grid.update(rectangle, ::decrease)
        } else if (instruction.startsWith("toggle")) {
            grid.update(rectangle) { increase(it, 2) }
        }
    }

    private fun increase(previous: Int, amount: Int) = previous + amount
    private fun decrease(previous: Int) = max(0, previous - 1)

}