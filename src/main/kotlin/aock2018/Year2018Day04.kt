package aock2018

import shared.frequencies
import shared.splitBefore
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class Year2018Day04(
    private val napsByGuard: Map<Int, List<IntRange>>,
) {
    constructor(input: String) : this(
        input.lines()
            .filter(String::isNotBlank)
            .map(GuardEvent::parse)
            .sortedBy(GuardEvent::timestamp)
            .napsByGuard(),
    )

    fun partOne(): Int {
        val (guard, naps) = napsByGuard.maxBy { (_, naps) -> naps.sumOf { it.count() } }
        return guard * naps.sleepiestMinute().key
    }

    fun partTwo(): Int {
        val (guard, sleepiestMinute) = napsByGuard
            .filterValues { it.isNotEmpty() }
            .mapValues { (_, naps) -> naps.sleepiestMinute() }
            .maxBy { (_, sleepiestMinute) -> sleepiestMinute.value }
        return guard * sleepiestMinute.key
    }

    private fun List<IntRange>.sleepiestMinute(): Map.Entry<Int, Int> = flatten()
        .frequencies()
        .maxBy { it.value }
}

private sealed interface GuardEvent {
    val timestamp: LocalDateTime

    data class ShiftStarted(
        override val timestamp: LocalDateTime,
        val guard: Int,
    ) : GuardEvent

    data class FellAsleep(override val timestamp: LocalDateTime) : GuardEvent
    data class WokeUp(override val timestamp: LocalDateTime) : GuardEvent

    companion object {
        private val regex = """\[(.+)] (.+)""".toRegex()
        private val guardRegex = """Guard #(\d+) begins shift""".toRegex()
        private val timestampFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

        fun parse(line: String): GuardEvent {
            val (rawTimestamp, description) = regex.matchEntire(line)!!.destructured
            val timestamp = LocalDateTime.parse(rawTimestamp, timestampFormat)
            return when (description) {
                "falls asleep" -> FellAsleep(timestamp)
                "wakes up" -> WokeUp(timestamp)
                else -> ShiftStarted(
                    timestamp,
                    guardRegex.matchEntire(description)!!.groupValues[1].toInt(),
                )
            }
        }
    }
}

private fun List<GuardEvent>.napsByGuard(): Map<Int, List<IntRange>> =
    splitBefore { it is GuardEvent.ShiftStarted }
        .groupBy(
            keySelector = { shift -> (shift.first() as GuardEvent.ShiftStarted).guard },
            valueTransform = { shift -> shift.drop(1).naps() },
        )
        .mapValues { (_, naps) -> naps.flatten() }

private fun List<GuardEvent>.naps(): List<IntRange> = chunked(2) { (fellAsleep, wokeUp) ->
    fellAsleep.timestamp.minute..<wokeUp.timestamp.minute
}
