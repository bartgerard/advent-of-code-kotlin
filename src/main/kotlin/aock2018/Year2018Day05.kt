package aock2018

data class Year2018Day05(
    private val polymer: String,
) {

    fun partOne(): Int = polymer.react().length

    fun partTwo(): Int {
        val reacted = polymer.react()
        return reacted.lowercase().toSet().minOf { type ->
            reacted.filterNot { it.equals(type, ignoreCase = true) }.react().length
        }
    }
}

private fun String.react(): String = fold(StringBuilder()) { reacted, unit ->
    if (reacted.isNotEmpty() && reacted.last() reactsWith unit) {
        reacted.deleteAt(reacted.lastIndex)
    } else {
        reacted.append(unit)
    }
}.toString()

private infix fun Char.reactsWith(other: Char) = this != other && equals(other, ignoreCase = true)
