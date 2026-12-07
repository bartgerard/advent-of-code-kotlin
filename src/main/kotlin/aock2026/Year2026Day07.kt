package aock2026

import shared.geometry2d.Point2dLong
import shared.geometry2d.Vector2dLong

data class Year2026Day07(
    private val instructions: Map<String, List<Instruction>>,
) {
    constructor(input: String) : this(
        input.lines()
            .map { line -> line.split(" is ", limit = 2) }
            .groupBy({ (name, _) -> name }, { (_, instruction) -> Instruction.parse(instruction) })
    )

    fun partOne(target: String) = locate(target)
        ?.let { "${it.x},${it.y}" }
        ?: error("$target cannot be located")

    fun partTwo() = partOne("X")

    private fun locate(
        target: String
    ): Point2dLong? {
        val dependencies = dependenciesOf(target)
        val relevant = instructions.filterKeys { it in dependencies }

        return fixedPoint(emptyMap<String, Point2dLong>()) { known -> known + newlyLocated(relevant, known) }[target]
    }

    private fun newlyLocated(
        relevant: Map<String, List<Instruction>>,
        known: Map<String, Point2dLong>
    ): Map<String, Point2dLong> = relevant
        .filterKeys { it !in known }
        .mapNotNull { (name, candidates) -> locate(name, candidates, known)?.let { name to it } }
        .toMap()

    private fun locate(
        name: String,
        candidates: List<Instruction>,
        known: Map<String, Point2dLong>
    ): Point2dLong? = candidates
        .mapNotNull { it.locate(known) }
        .distinct()
        .also { check(it.size <= 1) { "Conflicting locations for $name: $it" } }
        .firstOrNull()

    private fun dependenciesOf(
        target: String
    ): Set<String> = fixedPoint(setOf(target)) { names -> names + names.flatMap(::directDependenciesOf) }

    private fun directDependenciesOf(
        name: String
    ): List<String> = instructions[name].orEmpty().flatMap { it.dependencies }

    private fun <T> fixedPoint(
        initial: T,
        step: (T) -> T
    ): T = generateSequence(initial, step)
        .zipWithNext()
        .first { (previous, next) -> previous == next }
        .first

    sealed interface Instruction {
        fun locate(
            known: Map<String, Point2dLong>
        ): Point2dLong?

        val dependencies: List<String>
            get() = when (this) {
                is At -> emptyList()
                is From -> listOf(origin)
                is Between -> listOf(first, second)
            }

        companion object {
            fun parse(instruction: String): Instruction = when {
                instruction.startsWith("at ") -> At(Point2dLong.parse(instruction.removePrefix("at ")))
                instruction.startsWith("between ") -> instruction.removePrefix("between ")
                    .split(" and ")
                    .let { (first, second) -> Between(first, second) }

                instruction.contains(" from ") -> instruction.split(" from ")
                    .let { (vector, origin) -> From(origin, Vector2dLong.parse(vector)) }

                else -> error("Unknown instruction: $instruction")
            }
        }

        data class At(
            val point: Point2dLong
        ) : Instruction {
            override fun locate(known: Map<String, Point2dLong>) = point
        }

        data class From(
            val origin: String,
            val vector: Vector2dLong
        ) : Instruction {
            override fun locate(known: Map<String, Point2dLong>) = known[origin]
                ?.plus(vector)
        }

        data class Between(
            val first: String,
            val second: String
        ) : Instruction {
            override fun locate(known: Map<String, Point2dLong>) = known[first]
                ?.let { first -> known[second]?.let { second -> first.midpoint(second) } }
        }
    }
}
