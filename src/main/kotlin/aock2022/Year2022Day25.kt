package aock2022

import org.apache.commons.math3.util.ArithmeticUtils.pow

data class Year2022Day25(
    private val fuelRequirements: List<String>
) {
    constructor(input: String) : this(input.lines())

    fun partOne() = fuelRequirements
        .sumOf { fromSnafu(it) }
        .let { toSnafu(it) }

    fun partTwo() = 0L

    companion object {
        @JvmStatic
        fun fromSnafu(snafu: String) = snafu.toCharArray()
            .reversed()
            .withIndex()
            .sumOf { fromSnafuDigit(it.value) * pow(5L, it.index) }

        fun fromSnafuDigit(snafu: Char) = when (snafu) {
            '=' -> -2
            '-' -> -1
            '0' -> 0
            '1' -> 1
            '2' -> 2
            else -> error("invalid snafu: $snafu")
        }

        @JvmStatic
        fun toSnafu(number: Long): String = generateSequence(number) { (it + 2L) / 5L }
            .takeWhile { it != 0L }
            .map { toSnafuDigit(it) }
            .joinToString("")
            .reversed()
            .ifEmpty { "0" }

        fun toSnafuDigit(number: Long) = "012=-"[(number % 5L).toInt()]
    }
}
