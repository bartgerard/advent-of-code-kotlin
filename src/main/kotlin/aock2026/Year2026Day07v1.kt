package aock2026

import shared.Equation
import shared.EquationGraph
import shared.geometry2d.Point2dLong
import shared.geometry2d.Vector2dLong

data class Year2026Day07v1(
    private val equations: List<Equation<String, Point2dLong>>,
) {
    constructor(input: String) : this(input.lines().map(::parseEquation))

    fun partOne(target: String) = EquationGraph(equations)
        .solve(emptyMap(), target)
        ?.let { "${it.x},${it.y}" }
        ?: error("$target cannot be located")

    fun partTwo() = partOne("X") // fail

    data class At(
        val name: String,
        val point: Point2dLong,
    ) : Equation<String, Point2dLong> {
        override val variables = setOf(name)

        override fun solveFor(
            unknown: String,
            values: Map<String, Point2dLong>,
        ) = point
    }

    data class From(
        val name: String,
        val origin: String,
        val vector: Vector2dLong,
    ) : Equation<String, Point2dLong> {
        override val variables = setOf(name, origin)

        override fun solveFor(
            unknown: String,
            values: Map<String, Point2dLong>,
        ) = if (unknown == name) {
            values.getValue(origin) + vector
        } else {
            values.getValue(name) - vector
        }
    }

    data class Between(
        val name: String,
        val first: String,
        val second: String,
    ) : Equation<String, Point2dLong> {
        override val variables = setOf(name, first, second)

        override fun solveFor(
            unknown: String,
            values: Map<String, Point2dLong>,
        ) = when (unknown) {
            name -> values.getValue(first).midpoint(values.getValue(second))
            first -> mirror(values.getValue(second), values.getValue(name))
            else -> mirror(values.getValue(first), values.getValue(name))
        }

        private fun mirror(
            point: Point2dLong,
            center: Point2dLong,
        ) = center + (center - point)
    }

    companion object {
        private fun parseEquation(line: String): Equation<String, Point2dLong> {
            val (name, instruction) = line.split(" is ", limit = 2)

            return when {
                instruction.startsWith("at ") -> At(name, Point2dLong.parse(instruction.removePrefix("at ")))

                instruction.startsWith("between ") -> instruction
                    .removePrefix("between ")
                    .split(" and ")
                    .let { (first, second) -> Between(name, first, second) }

                instruction.contains(" from ") -> instruction
                    .split(" from ")
                    .let { (vector, origin) -> From(name, origin, Vector2dLong.parse(vector)) }

                else -> error("Unknown instruction: $line")
            }
        }
    }
}
