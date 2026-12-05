package aock2026

data class Year2026Day04(
    private val damagedBarcodes: List<String>,
) {
    constructor(input: String) : this(input.lines())

    fun partOne() = damagedBarcodes.sumOf { shortestSequenceLengthFor(it) }

    fun partTwo() = shortestSequenceLengthFor(damagedBarcodes.joinToString(separator = ""))

    private fun shortestSequenceLengthFor(
        damagedBarcode: String
    ) = (1..damagedBarcode.length).first { period -> isPrintableWithPeriod(damagedBarcode, period) }

    private fun isPrintableWithPeriod(
        damagedBarcode: String,
        period: Int
    ) = damagedBarcode.withIndex()
        .filter { it.value != '?' }
        .groupBy({ it.index % period }, { it.value })
        .values
        .all { colors -> colors.toSet().size == 1 }

    // TODO Trie Experiment?
    // 1. strip leading and trailing

}
