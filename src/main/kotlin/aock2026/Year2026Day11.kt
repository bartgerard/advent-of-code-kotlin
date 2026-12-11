package aock2026

import shared.range.length
import shared.range.merge
import shared.range.without

data class Year2026Day11(
    private val instructions: List<Instruction>,
) {
    constructor(input: String) : this(
        input.lines()
            .filter { it.isNotBlank() }
            .map { Instruction.parse(it) }
    )

    fun partOne() = run()

    fun partTwo() = instructions.reversed()
        .fold(listOf(2026L..2026L)) { ranges, instruction -> instruction.inputsLeadingTo(ranges) }
        .sumOf { it.length() }

    private fun run(
        item: Long = 2026L
    ) = instructions.fold(item) { acc, instruction ->
        instruction.execute(acc)
    }
}

data class Instruction(
    val operation: Operation,
    val condition: LongRange,
) {
    fun execute(acc: Long) = if (acc in condition) {
        operation.apply(acc)
    } else {
        acc
    }

    fun inputsLeadingTo(
        ranges: List<LongRange>,
    ): List<LongRange> {
        val skipped = ranges.flatMap { it.without(condition) }
        val executed = ranges.map { operation.inverse(it) }
            .map { maxOf(it.first, condition.first)..minOf(it.last, condition.last) }
        return (skipped + executed).merge()
    }

    companion object {
        private val REGEX = Regex("""acc = (acc|-?\d+) ([+-]) (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""")

        fun parse(line: String): Instruction {
            val (left, sign, right, operator, value) = REGEX.matchEntire(line)!!.destructured
            val operation = when (sign) {
                "+" if left == "acc" -> Operation.Add(right.toLong())
                "+" if right == "acc" -> Operation.Add(left.toLong())
                "-" if left == "acc" -> Operation.Add(-right.toLong())
                "-" if right == "acc" -> Operation.SubtractFrom(left.toLong())
                else -> error("Unsupported operation: $line")
            }
            val condition = when (operator) {
                "<" -> Long.MIN_VALUE..<value.toLong()
                ">" -> value.toLong() + 1..Long.MAX_VALUE
                else -> Long.MIN_VALUE..Long.MAX_VALUE
            }
            return Instruction(operation, condition)
        }
    }
}

sealed interface Operation {
    fun apply(acc: Long): Long

    fun inverse(range: LongRange): LongRange

    data class Add(
        val value: Long
    ) : Operation {
        override fun apply(acc: Long) = value + acc
        override fun inverse(range: LongRange) = range.first - value..range.last - value
    }

    data class SubtractFrom(
        val value: Long
    ) : Operation {
        override fun apply(acc: Long) = value - acc
        override fun inverse(range: LongRange) = value - range.last..value - range.first
    }
}

data class InstructionV1(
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

        fun parse(line: String): InstructionV1 {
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
            return InstructionV1(operation, condition)
        }
    }
}