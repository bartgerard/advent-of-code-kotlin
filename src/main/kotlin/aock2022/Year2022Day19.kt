package aock2022

import aock2022.Year2022Day19.Mineral.CLAY
import aock2022.Year2022Day19.Mineral.GEODE
import aock2022.Year2022Day19.Mineral.OBSIDIAN
import aock2022.Year2022Day19.Mineral.ORE
import shared.product

data class Year2022Day19(
    private val blueprints: List<Blueprint>,
) {
    constructor(input: String) : this(
        input.lines()
            .map { Blueprint(it) }
    )

    fun partOne() = blueprints.sumOf { it.id * it.maxGeodes(minutes = 24) }

    fun partTwo() = blueprints
        .take(3)
        .map { it.maxGeodes(minutes = 32) }
        .product()

    enum class Mineral {
        ORE,
        CLAY,
        OBSIDIAN,
        GEODE;

        companion object {
            fun parse(name: String) = valueOf(name.uppercase())
        }
    }

    data class Blueprint(
        val id: Long,
        val robotCosts: Map<Mineral, Minerals>,
    ) {
        constructor(line: String) : this(
            id = requireNotNull(ID_PATTERN.find(line)) { "No blueprint id in: $line" }
                .groupValues[1]
                .toLong(),
            robotCosts = ROBOT_PATTERN.findAll(line).associate { match ->
                val (robot, cost) = match.destructured
                Mineral.parse(robot) to Minerals.parse(cost)
            },
        )

        companion object {
            // "Blueprint 1: Each ore robot costs 4 ore. Each clay robot costs 2 ore. Each geode robot costs 2 ore and 7 obsidian."
            private val ID_PATTERN = "Blueprint (\\d+):".toRegex()
            private val ROBOT_PATTERN = "Each (\\w+) robot costs ([^.]+)\\.".toRegex()
        }

        private val maxUsefulRobots: Map<Mineral, Long> = Mineral.entries.associateWith { mineral ->
            if (mineral == GEODE) {
                Long.MAX_VALUE
            } else {
                robotCosts.values.maxOf { it[mineral] }
            }
        }

        fun maxGeodes(minutes: Long): Long = maxGeodes(
            state = State.start(minutes),
            bestSoFar = 0L,
        )

        private fun maxGeodes(
            state: State,
            bestSoFar: Long,
        ): Long {
            // Option 1: build nothing more and let the geode robots work until the end.
            val best = maxOf(bestSoFar, state.geodesWhenIdle())

            // Even the best case can't beat what we have: stop exploring this branch.
            if (state.geodesUpperBound() <= best) {
                return best
            }

            // Option 2: wait for one robot, build it, and continue from there.
            // Geode first: a high best early cuts more branches later.
            return listOf(GEODE, OBSIDIAN, CLAY, ORE)
                .mapNotNull { robot -> state.build(robot) }
                .fold(best) { currentBest, next -> maxGeodes(next, currentBest) }
        }

        private fun State.build(robot: Mineral): State? {
            if (robots[robot] >= maxUsefulRobots.getValue(robot)) {
                return null
            }
            val cost = robotCosts.getValue(robot)
            val waitingMinutes = minutesUntilAffordable(cost) ?: return null
            val minutesSpent = waitingMinutes + 1
            if (minutesSpent >= minutesLeft) {
                return null
            }
            return State(
                minutesLeft = minutesLeft - minutesSpent,
                robots = robots + Minerals.of(robot),
                stock = stock + robots * minutesSpent - cost,
            )
        }
    }

    data class State(
        val minutesLeft: Long,
        val robots: Minerals,
        val stock: Minerals,
    ) {
        fun geodesWhenIdle() = stock.geode + robots.geode * minutesLeft

        // A free geode robot every remaining minute: robot collects (minutesLeft - 1) + ... + 1 + 0 extra geodes.
        fun geodesUpperBound() = geodesWhenIdle() + (0..<minutesLeft).sum()

        fun minutesUntilAffordable(cost: Minerals): Long? = Mineral.entries.maxOf { mineral ->
            val missing = cost[mineral] - stock[mineral]
            val collectedPerMinute = robots[mineral]
            when {
                missing <= 0 -> 0L
                collectedPerMinute == 0L -> return null
                else -> Math.ceilDiv(missing, collectedPerMinute)
            }
        }

        companion object {
            fun start(minutes: Long) = State(
                minutesLeft = minutes,
                robots = Minerals(ore = 1),
                stock = Minerals(),
            )
        }
    }

    data class Minerals(
        val ore: Long = 0,
        val clay: Long = 0,
        val obsidian: Long = 0,
        val geode: Long = 0,
    ) {
        operator fun get(mineral: Mineral) = when (mineral) {
            ORE -> ore
            CLAY -> clay
            OBSIDIAN -> obsidian
            GEODE -> geode
        }

        operator fun plus(other: Minerals) = Minerals(
            ore = ore + other.ore,
            clay = clay + other.clay,
            obsidian = obsidian + other.obsidian,
            geode = geode + other.geode,
        )

        operator fun minus(other: Minerals) = Minerals(
            ore = ore - other.ore,
            clay = clay - other.clay,
            obsidian = obsidian - other.obsidian,
            geode = geode - other.geode,
        )

        operator fun times(factor: Long) = Minerals(
            ore = ore * factor,
            clay = clay * factor,
            obsidian = obsidian * factor,
            geode = geode * factor,
        )

        companion object {
            private val AMOUNT_PATTERN = "(\\d+) (\\w+)".toRegex()

            // "2 ore and 7 obsidian"
            fun parse(text: String) = AMOUNT_PATTERN.findAll(text)
                .map { match ->
                    val (amount, mineral) = match.destructured
                    of(Mineral.parse(mineral), amount.toLong())
                }
                .fold(Minerals()) { total, next -> total + next }

            fun of(
                mineral: Mineral,
                amount: Long = 1,
            ) = when (mineral) {
                ORE -> Minerals(ore = amount)
                CLAY -> Minerals(clay = amount)
                OBSIDIAN -> Minerals(obsidian = amount)
                GEODE -> Minerals(geode = amount)
            }
        }
    }
}
