package aock2026

data class Year2026Day05(
    private val buttons: List<Button>,
) {
    companion object {
        private val BUTTON = Regex("""\[([^]]+)]""")

        fun parse(input: String): List<Button> = BUTTON.findAll(input)
            .map { Button.parse(it.groupValues[1]) }
            .toList()
    }

    constructor(input: String) : this(parse(input))

    fun partOne() = reachableWithin(presses = 3).sum()

    // quick and dirty :-)

    //fun partTwo() = (1..100)
    //    .fold(setOf(0L)) { reachable, _ ->
    //        reachable + reachable
    //            .flatMap { display -> buttons.map { it.press(display) } }
    //            .toSet()
    //            .filter { it < 10000L }
    //            .toSet()
    //    }
    //    .sum()

    // nice and exact

    fun partTwo() = reachable(maxDisplayValue = 9999L).sum()

    private fun reachable(
        maxDisplayValue: Long
    ): Set<Long> =
        generateSequence(setOf(0L) to setOf(0L)) { (seen, frontier) ->
            val next = frontier
                .flatMap { display -> buttons.map { it.press(display) } }
                .filter { it <= maxDisplayValue && it !in seen }
                .toSet()
            (seen + next) to next
        }
            .first { (_, frontier) -> frontier.isEmpty() }
            .first

    private fun reachableWithin(presses: Int): Set<Long> = (1..presses)
        .fold(setOf(0L)) { reachable, _ ->
            reachable + reachable
                .flatMap { display -> buttons.map { it.press(display) } }
                .toSet()
        }

    sealed interface Button {

        companion object {
            fun parse(label: String): Button = when {
                label == "oct" -> Octal
                label == "bksp" -> Backspace
                label.startsWith("*") -> Multiply(label.drop(1).toLong())
                label.startsWith("/") -> Divide(label.drop(1).toLong())
                "->" in label -> label.split("->")
                    .let { (from, to) -> Replace(from, to) }

                else -> Append(label)
            }
        }

        fun press(display: Long): Long

        data class Append(
            private val digits: String
        ) : Button {
            override fun press(display: Long) = (display.toString() + digits)
                .toLong()
        }

        data class Multiply(
            private val factor: Long
        ) : Button {
            override fun press(display: Long) = display * factor
        }

        data class Divide(
            private val divisor: Long
        ) : Button {
            override fun press(display: Long) = display / divisor
        }

        data class Replace(
            private val from: String, private val to: String
        ) : Button {
            override fun press(display: Long) = display.toString()
                .replace(from, to)
                .toLong()
        }

        data object Octal : Button {
            override fun press(display: Long) = display.toString(8)
                .toLong()
        }

        data object Backspace : Button {
            override fun press(display: Long) = display.toString()
                .dropLast(1)
                .ifEmpty { "0" }
                .toLong()
        }
    }
}
