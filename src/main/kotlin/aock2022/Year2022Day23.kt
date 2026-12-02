package aock2022

import shared.geometry2d.Point2dInt
import shared.geometry2d.Rectangle2dInt
import shared.geometry2d.Vector2dInt
import shared.grid2d.CharGrid
import shared.spatial.Direction.EAST
import shared.spatial.Direction.NORTH
import shared.spatial.Direction.NORTH_EAST
import shared.spatial.Direction.NORTH_WEST
import shared.spatial.Direction.SOUTH
import shared.spatial.Direction.SOUTH_EAST
import shared.spatial.Direction.SOUTH_WEST
import shared.spatial.Direction.WEST

private const val ELF = '#'

private val MOVES = listOf(
    NORTH to setOf(NORTH, NORTH_EAST, NORTH_WEST),
    SOUTH to setOf(SOUTH, SOUTH_EAST, SOUTH_WEST),
    WEST to setOf(WEST, NORTH_WEST, SOUTH_WEST),
    EAST to setOf(EAST, NORTH_EAST, SOUTH_EAST),
)

data class Year2022Day23(
    private val elves: Set<Point2dInt>,
) {
    constructor(input: String) : this(CharGrid(input).findAll(ELF).toSet())

    fun partOne(): Long {
        val spread = (0..<10).fold(elves) { elves, round -> elves.spread(round) }

        return Rectangle2dInt.surrounding(spread).area() - spread.size
    }

    fun partTwo() = firstRoundWithoutMovement(elves, 0)

    private tailrec fun firstRoundWithoutMovement(
        elves: Set<Point2dInt>,
        round: Int
    ): Long {
        val spread = elves.spread(round)

        return if (spread == elves) {
            round + 1L
        } else {
            firstRoundWithoutMovement(spread, round + 1)
        }
    }

    private fun Set<Point2dInt>.spread(
        round: Int
    ): Set<Point2dInt> {
        val proposals = associateWith { propose(it, round) }
        val collisions = proposals.values.filterNotNull()
            .groupingBy { it }
            .eachCount()
            .filter { it.value > 1 }
            .map { it.key }
            .toSet()

        return proposals
            .map { (elf, proposal) ->
                if (proposal != null && !collisions.contains(proposal)) {
                    proposal
                } else {
                    elf
                }
            }
            .toSet()
    }

    private fun Set<Point2dInt>.propose(
        elf: Point2dInt,
        round: Int
    ): Point2dInt? {
        if ((elf + Vector2dInt.SURROUNDING).none { it in this }) {
            return null
        }

        return MOVES.indices
            .map { MOVES[(round + it) % MOVES.size] }
            .firstOrNull { (_, checks) -> (elf + checks).none { it in this } }
            ?.let { (direction, _) -> elf + direction }
    }
}
