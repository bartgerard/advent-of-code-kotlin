package aock2025

import shared.distinctPairs
import shared.geometry3d.Point3dDouble
import shared.product
import shared.toDoubles

private typealias Connection = Pair<Point3dDouble, Point3dDouble>

data class Year2025Day08(
    private val points: Set<Point3dDouble>
) {
    constructor(input: String) : this(
        input.lines()
            .map { it.toDoubles().let { (x, y, z) -> Point3dDouble(x, y, z) } }
            .toSet()
    )

    fun partOne(connections: Int): Int {
        val playground = Playground()

        connectionsSortedByDistance()
            .take(connections)
            .forEach { playground.merge(it) }

        return playground.circuits
            .map { it.size() }
            .sortedDescending()
            .take(3)
            .product()
    }

    fun partTwo(): Int {
        val playground = Playground()

        connectionsSortedByDistance()
            .forEach { connection ->
                playground.merge(connection)

                if (playground.size() == points.size) {
                    return (connection.first.x * connection.second.x).toInt()
                }
            }

        error("should not reach here")
    }

    private fun connectionsSortedByDistance(): Sequence<Pair<Point3dDouble, Point3dDouble>> = points.distinctPairs()
        .sortedBy { it.first.euclideanDistanceTo(it.second) }
}

private data class Playground(
    val circuits: MutableSet<Circuit> = mutableSetOf(),
) {
    fun merge(connection: Connection) {
        val impactedCircuits = circuits
            .filter { circuit -> circuit.contains(connection.first) || circuit.contains(connection.second) }
            .toSet()

        circuits.removeAll(impactedCircuits)
        circuits += Circuit.merge(impactedCircuits).add(connection)
    }

    fun size(): Int = circuits.sumOf { it.size() }
}

private data class Circuit(
    val junctionBoxes: MutableSet<Point3dDouble>,
) {
    companion object {
        fun merge(circuits: Collection<Circuit>): Circuit {
            return Circuit(circuits.flatMap { it.junctionBoxes }.toMutableSet())
        }
    }

    fun add(connection: Connection): Circuit {
        junctionBoxes.add(connection.first)
        junctionBoxes.add(connection.second)
        return this
    }

    fun contains(point: Point3dDouble): Boolean = junctionBoxes.contains(point)

    fun size(): Int = junctionBoxes.size
}