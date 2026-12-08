package aock2026

data class Year2026Day08(
    private val parameters: PasswordParameters,
) {
    constructor(input: String) : this(
        input.lines()
            .map { it.substringAfter(": ") }
            .let {
                PasswordParameters(
                    it[0],
                    it[1].toInt(),
                    it[2].toInt()
                )
            }
    )

    fun partOne() = parameters.generatePassword()
    fun partTwo() = 0L
}

data class PasswordParameters(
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