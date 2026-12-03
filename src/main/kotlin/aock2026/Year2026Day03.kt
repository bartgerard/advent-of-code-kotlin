package aock2026

import shared.distinctPairs
import shared.geometry2d.Point2dInt
import shared.geometry2d.Vector2dInt
import shared.grid2d.CharGrid

private const val TREE = '#'
private const val GROUND = '.'

data class Year2026Day03(
    private val grid: CharGrid,
) {
    constructor(input: String) : this(CharGrid(input))

    private val trees = grid.findAll(TREE).toSet()

    fun partOne(): Int = countSquares(orthogonalOnly = true)

    fun partTwo(): Int = countSquares(orthogonalOnly = false)

    private fun countSquares(
        orthogonalOnly: Boolean = true
    ): Int {
        val combinations = trees.distinctPairs()
        val squares = mutableSetOf<Set<Point2dInt>>()

        combinations.forEach { (p1, p2) ->
            val candidates = a(p1, p2, orthogonalOnly)

            candidates.filter { candidate -> candidate.all { it in trees } }
                .forEach { candidate ->
                    squares.add(buildSet {
                        addAll(candidate)
                        add(p1)
                        add(p2)
                    })
                }
        }

        return squares.size
    }

    //
    // p3b <- p1 -> p3a
    //        |
    //        v
    // p4b <- p2 -> p4a
    private fun a(
        p1: Point2dInt,
        p2: Point2dInt,
        orthogonalOnly: Boolean,
    ): Set<Set<Point2dInt>> {
        if (orthogonalOnly && p1.x != p2.x && p1.y != p2.y) {
            return emptySet()
        }

        return buildSet {
            val v1 = p2 - p1

            val v2 = Vector2dInt(-v1.y, v1.x)

            add(setOf(p1 + v2, p2 + v2))
            add(setOf(p1 - v2, p2 - v2))
        }
    }
}