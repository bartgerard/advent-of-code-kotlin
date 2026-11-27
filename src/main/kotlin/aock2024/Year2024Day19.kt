package aock2024

import shared.memoization.memoize
import shared.splitByEmptyLine

data class Year2024Day19(
    private val towels: List<String>,
    private val designs: List<String>
) {
    companion object {
        fun toRegex(towels: List<String>) =
            towels.joinToString(separator = ")|(", prefix = "^(?:(", postfix = "))+\$").toRegex()

    }

    constructor(input: String) : this(input.splitByEmptyLine())
    constructor(input: List<String>) : this(
        input[0].split(", "),
        input[1].lines()
    )

    fun partOne() = designs.count { isPossible(it, towels) }
    fun partTwo() = designs.sumOf(countPossibilities)

    fun isPossible(design: String, towels: List<String>): Boolean = toRegex(towels).matches(design)

    private val countPossibilities = memoize<String, Long> { recurse, design ->
        if (design.isEmpty()) {
            1L
        } else {
            towels.filter { design.startsWith(it) }
                .sumOf { recurse(design.drop(it.length)) }
        }
    }

}