package aock2026

import shared.frequencies
import shared.product
import shared.toLongs

data class Year2026Day01(
    private val input: List<Long>,
) {
    constructor(input: String) : this(input.toLongs())

    fun partOne() = input.frequencies()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .product()

    fun partTwo() = input.frequencies()
        .entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .product()
}