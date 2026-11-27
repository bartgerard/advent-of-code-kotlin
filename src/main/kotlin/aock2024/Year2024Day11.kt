package aock2024

import shared.memoization.memoize
import shared.toLongs
import kotlin.math.log10
import kotlin.math.pow

data class Year2024Day11(
    private val stones: List<Long>
) {
    companion object {
        private val EXPAND = memoize<Pair<Long, Int>, Long> { recurse, (stone, blinks) ->
            if (blinks == 0) {
                1L
            } else {
                blink(stone).sumOf { recurse(it to blinks - 1) }
            }
        }

        fun expand(stone: Long, blinks: Int): Long = EXPAND(stone to blinks)

        fun blink(stone: Long): List<Long> {
            val length = log10(stone.toDouble()).toInt() + 1

            return when {
                stone == 0L -> listOf(1L)
                length % 2 == 0 -> stone.let {
                    val base = 10.0.pow(length / 2).toLong()

                    listOf(it / base, it % base)
                }

                else -> listOf(stone * 2024)
            }
        }
    }

    constructor(input: String) : this(input.toLongs())

    fun stonesAfter(blinks: Int): Long = stones.sumOf { expand(it, blinks) }

}