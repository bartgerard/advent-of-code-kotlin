package aock2022

private const val DECRYPTION_KEY = 811_589_153L

data class Year2022Day20(
    private val numbers: List<Long>,
) {
    constructor(input: String) : this(
        input.lines()
            .filter { it.isNotBlank() }
            .map { it.trim().toLong() }
    )

    fun partOne() = numbers
        .mixed(rounds = 1)
        .groveCoordinates()

    fun partTwo() = numbers
        .map { it * DECRYPTION_KEY }
        .mixed(rounds = 10)
        .groveCoordinates()

    private fun List<Long>.mixed(
        rounds: Int,
    ): List<Long> {
        val originalOrder = withIndex().toList()
        val mixed = originalOrder.toMutableList()
        repeat(rounds) {
            originalOrder.forEach { entry ->
                val from = mixed.indexOf(entry)
                mixed.removeAt(from)
                mixed.add(
                    (from + entry.value).mod(mixed.size),
                    entry,
                )
            }
        }
        return mixed.map { it.value }
    }

    private fun List<Long>.groveCoordinates(): Long {
        val zero = indexOf(0L)
        return listOf(1000, 2000, 3000).sumOf { offset ->
            this[(zero + offset) % size]
        }
    }
}
