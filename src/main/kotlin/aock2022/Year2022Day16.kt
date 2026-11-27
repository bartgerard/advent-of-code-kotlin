package aock2022

import shared.algorithm.bfs.BreadthFirstSearch
import shared.binary.BitMask

data class Year2022Day16(
    private val valves: Map<String, Valve>
) {
    constructor(
        input: String
    ) : this(
        input.lines()
            .map { Valve.parse(it) }
            .associateBy { it.fromValve }
    )

    // Only valves worth opening; their index is their bit in the opened BitMask.
    private val usefulValves = valves.values.filter { it.rate > 0 }

    // Walking distance between the start and every useful valve: the zero-rate valves are just corridors.
    private val distances = BreadthFirstSearch.allPairsDistances(usefulValves.map { it.fromValve } + START) {
        valves.getValue(it).toValves
    }

    fun partOne() = bestPressurePerOpenedSet(30).values.max()
    fun partTwo() = bestPressurePerOpenedSet(26).entries.toList()
        .let { best ->
            // You and the elephant act independently, so combine two plans that never open the same valve.
            best.maxOf { (yourValves, yourPressure) ->
                best.filter { (elephantValves, _) -> yourValves isDisjointWith elephantValves }
                    .maxOf { (_, elephantPressure) -> yourPressure + elephantPressure }
            }
        }

    // The most pressure released for every set of valves that can be opened in time: stopping early is always a valid plan.
    private fun bestPressurePerOpenedSet(
        timeLeft: Int
    ): Map<BitMask, Long> {
        val best = mutableMapOf<BitMask, Long>()
        visit(START, timeLeft, BitMask(), 0L, best)
        return best
    }

    // A valve opened with t minutes left releases rate * t in total, so each step jumps straight to the next valve to open.
    private fun visit(
        current: String,
        timeLeft: Int,
        opened: BitMask,
        pressure: Long,
        best: MutableMap<BitMask, Long>
    ) {
        best.merge(opened, pressure, ::maxOf)

        usefulValves.withIndex()
            .filter { (index, _) -> index !in opened }
            .forEach { (index, valve) ->
                val distance = distances.getValue(current)[valve.fromValve] ?: return@forEach
                val remaining = timeLeft - distance - 1

                if (remaining > 0) {
                    visit(valve.fromValve, remaining, opened + index, pressure + valve.rate.toLong() * remaining, best)
                }
            }
    }

    companion object {
        private const val START = "AA"
    }
}

data class Valve(
    val fromValve: String,
    val rate: Int,
    val toValves: List<String>
) {
    companion object {
        private val regex =
            "Valve (?<fromValve>\\w+) has flow rate=(?<rate>\\d+); tunnels? leads? to valves? (?<toValves>.+)".toRegex()

        fun parse(
            line: String
        ): Valve {
            val (fromValve, rate, toValves) = regex.matchEntire(line)!!.destructured
            return Valve(fromValve, rate.toInt(), toValves.split(", "))
        }
    }
}
