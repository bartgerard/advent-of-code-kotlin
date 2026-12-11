package aock2026

data class Year2026Day11(
    private val instructions: List<Instruction>,
) {
    constructor(input: String) : this(
        input.lines()
            .filter { it.isNotBlank() }
            .map { Instruction.parse(it) }
    )

    fun partOne() = run()
    fun partTwo() = 0L

    private fun run(
        item: Long = 2026L
    ) = instructions.fold(item) { acc, instruction ->
        instruction.execute(acc)
    }

    data class Instruction(
        val operation: (Long) -> Long,
        val condition: (Long) -> Boolean,
    ) {
        fun execute(acc: Long) = if (condition(acc)) {
            operation(acc)
        } else {
            acc
        }

        companion object {
            private val REGEX = Regex("""acc = (acc|-?\d+) ([+-]) (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""")

            fun parse(line: String): Instruction {
                val (left, sign, right, operator, value) = REGEX.matchEntire(line)!!.destructured
                val l = left.toLongOrNull()
                val r = right.toLongOrNull()
                val operation: (Long) -> Long = when (sign) {
                    "+" -> { acc -> (l ?: acc) + (r ?: acc) }
                    else -> { acc -> (l ?: acc) - (r ?: acc) }
                }
                val threshold = value.toLongOrNull() ?: 0
                val condition: (Long) -> Boolean = when (operator) {
                    "<" -> { acc -> acc < threshold }
                    ">" -> { acc -> acc > threshold }
                    else -> { _ -> true }
                }
                return Instruction(operation, condition)
            }
        }
    }
}
