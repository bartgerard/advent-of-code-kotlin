package shared.range

import kotlin.math.max
import kotlin.math.min

fun LongRange.length(): Long = if (isEmpty()) 0L else last - first + 1
fun LongProgression.length(): Long = if (isEmpty()) 0L else max(first, last) - min(first, last) + 1

operator fun LongRange.contains(other: LongRange) = this.contains(other.first) && this.contains(other.last)
fun LongRange.containsRange(other: LongRange) = this.first <= other.first && other.last <= this.last
fun LongRange.overlaps(other: LongRange) = this.first <= other.last && other.first <= this.last

fun LongRange.innerRange(): LongRange = first + 1..<last

fun LongRange.without(subtrahend: LongRange): List<LongRange> {
    if (this == subtrahend) {
        return emptyList()
    } else if (!overlaps(subtrahend)) {
        return listOf(this)
    }

    val sequence1 = if (this.first < subtrahend.first) {
        sequenceOf(this.first..<subtrahend.first)
    } else {
        emptySequence()
    }
    val sequence2 = if (subtrahend.last < this.last) {
        sequenceOf(subtrahend.last + 1..this.last)
    } else {
        emptySequence()
    }

    return sequenceOf(sequence1, sequence2)
        .flatten()
        .toList()
}

fun LongRange.without(subtrahends: Collection<LongRange>): List<LongRange> {
    val intersectingSubtrahends = subtrahends.filter { overlaps(it) }

    if (intersectingSubtrahends.isEmpty()) {
        return listOf(this)
    } else if (intersectingSubtrahends.size == 1) {
        return without(intersectingSubtrahends.first())
    }

    val innerGaps = intersectingSubtrahends.gaps().filter { overlaps(it) }
    val min: Long = intersectingSubtrahends.minOfOrNull { it.first } ?: Long.MIN_VALUE
    val max: Long = intersectingSubtrahends.maxOfOrNull { it.last } ?: Long.MAX_VALUE

    val outerGaps = without(min..max)

    return sequenceOf(innerGaps, outerGaps)
        .flatten()
        .sortedBy { it.first }
        .toList()
}

fun Collection<LongRange>.without(subtrahends: Collection<LongRange>): List<LongRange> = this.merge()
    .flatMap { it.without(subtrahends) }

fun Collection<Long>.toRanges(): List<LongRange> {
    if (this.isEmpty()) {
        return emptyList()
    } else if (this.size == 1) {
        return listOf(this.first()..this.first())
    }

    val sorted = this.sorted()
    val nonConsecutiveIndices = (1..<sorted.size).filter { sorted[it - 1] + 1 != sorted[it] }

    val borderIndices = buildList {
        add(0)
        addAll(nonConsecutiveIndices)
        add(sorted.size)
    }

    return borderIndices.zipWithNext { i, j -> sorted[i]..sorted[j - 1] }
}

fun allIntersections(ranges: Collection<LongRange>): List<LongRange> {
    if (ranges.isEmpty()) {
        return emptyList()
    }

    val keyValues = buildSet {
        addAll(ranges.map { it.first })
        addAll(ranges.map { it.last + 1 })
    }
        .sorted()

    if (keyValues.size == 1) {
        return listOf(keyValues[0]..keyValues[0])
    }

    return keyValues.zipWithNext { i, j -> i..<j }
}

fun Collection<LongRange>.usedIntersections(): List<LongRange> = allIntersections(this)
    .filter { intersection -> this.any { it.contains(intersection.first) } }

fun Collection<LongRange>.gaps(): List<LongRange> {
    val sortedIntersections = this.usedIntersections()

    if (sortedIntersections.size <= 1) {
        return emptyList()
    }

    return sortedIntersections.zipWithNext()
        .filter { it.first.last + 1 != it.second.first }
        .map { it.first.last + 1..<it.second.first }
}

/**
 * Merges overlapping and adjacent ranges (e.g. 0..2 and 3..5 become 0..5), sorted by start.
 */
fun Collection<LongRange>.merge(): List<LongRange> {
    val merged = mutableListOf<LongRange>()

    for (range in filterNot { it.isEmpty() }.sortedBy { it.first }) {
        val previous = merged.lastOrNull()

        // range.first - 1 instead of previous.last + 1, so previous.last == Long.MAX_VALUE does not overflow
        if (previous != null && range.first - 1 <= previous.last) {
            merged[merged.lastIndex] = previous.first..maxOf(previous.last, range.last)
        } else {
            merged += range
        }
    }

    return merged
}

fun MutableList<LongRange>.mergeOneInPlace(newRange: LongRange) {
    val overlappingRanges = buildList {
        addAll(this@mergeOneInPlace.filter { it.overlaps(newRange) })
        add(newRange)
    }

    removeAll(overlappingRanges)
    add(overlappingRanges.minOf { it.first }..overlappingRanges.maxOf { it.last })

    sortBy { it.first }
}

fun Collection<LongRange>.mergeOne(newRange: LongRange): List<LongRange> {
    val overlappingRanges = buildList {
        addAll(this@mergeOne.filter { it.overlaps(newRange) })
        add(newRange)
    }

    return buildList {
        addAll(this@mergeOne)
        removeAll(overlappingRanges)
        add(overlappingRanges.minOf { it.first }..overlappingRanges.maxOf { it.last })
    }
        .sortedBy { it.first }
}

fun main() {
    println((1L..5L).length())
    println(listOf(1L, 2L, 3L, 10L, 11L, 12L).toRanges())
    println(listOf((1L..5L), (3L..10L), (23L..40L)).merge())
    println(listOf((3L..10L), (23L..40L)).mergeOne(11L..39L))
}