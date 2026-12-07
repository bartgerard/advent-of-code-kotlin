package aock2026

import shared.LinearSystem

data class Year2026Day07(
    private val equations: List<Pair<String, String>>,
) {
    constructor(input: String) : this(
        input.lines()
            .map(::toEquations)
    )

    fun partOne(target: String) = locate(target)

    fun partTwo() = locate("X")

    private fun locate(target: String): String {
        val (xEquations, yEquations) = equations.unzip()
        val x = LinearSystem.parse(xEquations).solve(target)
        val y = LinearSystem.parse(yEquations).solve(target)

        check(x != null && y != null) {
            "$target cannot be located"
        }

        return "$x,$y"
    }

    companion object {
        private fun toEquations(line: String): Pair<String, String> {
            val (name, instruction) = line.split(" is ", limit = 2)

            return when {
                instruction.startsWith("at ") -> instruction
                    .removePrefix("at ")
                    .split(",")
                    .let { (x, y) -> "$name = $x" to "$name = $y" }

                instruction.startsWith("between ") -> instruction
                    .removePrefix("between ")
                    .split(" and ")
                    .let { (first, second) -> "2$name - $first - $second = 0" }
                    .let { it to it }

                instruction.contains(" from ") -> instruction
                    .split(" from ")
                    .let { (vector, origin) ->
                        val (x, y) = vector.split(",")

                        "$name - $origin = $x" to "$name - $origin = $y"
                    }

                else -> error("Unknown instruction: $line")
            }
        }
    }
}
