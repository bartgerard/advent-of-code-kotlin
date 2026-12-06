package aock2026

import shared.Connection
import shared.Network
import shared.geometry2d.Point2dInt
import shared.toIntegers

data class Year2026Day06(
    private val instructionManual: Map<Int, List<Int>>,
) {

    constructor(input: String) : this(
        input.lines()
            .map { line -> line.split("-") }
            .associate { it[0].toInt() to it[1].toIntegers() }
    )

    private val network = Connection.fromMap(instructionManual)
        .let { Network.ofBidirectional(connections = it) }

    private val corners = network.connectionsByNode
        .filter { (_, values) -> values.size == 2 }
        .map { (key, _) -> key }
        .toSet()

    private val edges = network.connectionsByNode
        .filter { (_, values) -> values.size <= 3 }
        .map { (key, _) -> key }
        .toSet()

    fun partOne() = findMiddle()

    fun partTwo(
        coordinates: List<String>,
        light: Int,
    ): String {
        val distancesFromGiven = coordinates
            .mapIndexed { index, coordinate ->
                Point2dInt.parse(coordinate) to distancesFrom(index + 1)
            }
        val known = edges
            .mapNotNull { id ->
                locate(distancesFromGiven.map { (anchor, distances) -> anchor to distances.getValue(id) })
                    .singleOrNull()
                    ?.let { id to it }
            }
        val distancesFromLight = distancesFrom(light)

        return locate(known.map { (id, anchor) -> anchor to distancesFromLight.getValue(id) })
            .single()
            .let { "${it.x},${it.y}" }
    }

    private fun findMiddle(): Int {
        val seen = corners.toMutableSet()
        val ongoing = corners.toMutableSet()

        while (ongoing.isNotEmpty()) {
            val new = ongoing
                .mapNotNull { network.connectionsByNode[it] }
                .flatten()
                .distinct()
                .filterNot { it in seen }

            if (new.size == 1) {
                return new.first()
            }

            ongoing.clear()
            ongoing += new
            seen += new
        }

        error("Middle not found")
    }

    private fun distancesFrom(
        light: Int
    ) = generateSequence(setOf(light) to setOf(light)) { (frontier, seen) ->
        (frontier.flatMap { network.connectionsByNode.getValue(it) }.toSet() - seen)
            .let { next -> next to seen + next }
    }
        .takeWhile { (frontier, _) -> frontier.isNotEmpty() }
        .flatMapIndexed { distance, (frontier, _) -> frontier.map { it to distance } }
        .toMap()

    private fun locate(
        anchors: List<Pair<Point2dInt, Int>>
    ) = anchors.minBy { (_, distance) -> distance }
        .let { (center, radius) -> center.pointsAtDistance(radius) }
        .filter { candidate -> anchors.all { (anchor, distance) -> candidate.manhattan(anchor) == distance } }
}