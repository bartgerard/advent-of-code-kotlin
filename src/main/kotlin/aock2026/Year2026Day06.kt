package aock2026

import shared.Connection
import shared.Network
import shared.toIntegers

data class Year2026Day06(
    private val instructionManual: Map<Int, List<Int>>,
) {

    constructor(input: String) : this(
        input.lines()
            .map { line -> line.split("-") }
            .associate { it[0].toInt() to it[1].toIntegers() }
    )

    fun partOne() = findMiddle()

    fun partTwo() = 0L

    private fun findMiddle(): Int {
        val network = Connection.fromMap(instructionManual)
            .let { Network.ofBidirectional(connections = it) }

        val corners = network.connectionsByNode
            .filter { (_, values) -> values.size == 2 }
            .map { (key, _) -> key }
            .toSet()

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
}