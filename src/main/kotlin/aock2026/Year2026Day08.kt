package aock2026

import shared.triangular

data class Year2026Day08(
    private val parameters: PasswordParameters,
) {
    constructor(input: String) : this(
        input.lines()
            .map { it.substringAfter(": ") }
            .let {
                PasswordParameters(
                    it[0],
                    it[1].toLong(),
                    it[2].toInt()
                )
            }
    )

    fun partOne() = parameters.generatePassword()
    fun partTwo() = parameters.withOffset(100000000000000L)
        .generatePassword()
}

data class PasswordParameters(
    private val seed: String,
    private val start: Long,
    private val length: Int,
) {
    fun generatePassword() = (start until start + length)
        .asSequence()
        .map(::charAt)
        .joinToString("")

    private fun charAt(
        position: Long
    ) = seed[resolvePosition(position).toInt() - 1]

    // abcde| 0
    // abcde|a 1 (+1)
    // abcde|acb 3 (+2)
    // abcde|acbedc 6 (+3)
    // abcde|acbedccaed 10 (+4)
    // abcde|acbedccaedebcae 15 (+5)
    // 1 + 2 + 3 + 4 + 5 + ...
    // seed + n * (n + 1) / 2 = seed + triangular(n)

    // 1
    // 132
    // 132543
    // 1325433154
    // 132543315452315

    // 1. calculate step containing position
    // 2. calculate offset within step
    // 3. calculate previous position
    // REPEAT for previous position
    private tailrec fun resolvePosition(
        position: Long, // 1-based
    ): Long {
        if (position <= seed.length) {
            return position
        }

        val step = stepContaining(position)
        val offsetWithinStep = position - lengthAfter(step - 1) // 1-based

        // offsetWithinStep + origin = 2 * step
        // origin = 2 * step - offsetWithinStep
        return resolvePosition(2 * step - offsetWithinStep)
    }

    private fun stepContaining(
        position: Long,
    ) = generateSequence(1L) { it + 1L }
        .first { lengthAfter(it) >= position }

    private fun lengthAfter(
        step: Long,
    ) = seed.length + triangular(step) // step * (step + 1) / 2

    fun withOffset(
        offset: Long
    ) = copy(start = start + offset)
}

data class PasswordParametersV1(
    private val seed: String,
    private val start: Int,
    private val length: Int,
) {
    private val targetLength = start + length - 1

    fun generatePassword() = generateSequence(seed to 1) { (current, n) ->
        val segment = current.substring(n - 1, n - 1 + n)
        (current + segment.reversed()) to (n + 1)
    }
        .first { (value, _) -> value.length >= targetLength }
        .first
        .substring(start - 1, targetLength)

}