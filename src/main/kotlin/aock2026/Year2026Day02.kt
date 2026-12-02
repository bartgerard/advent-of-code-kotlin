package aock2026

data class Year2026Day02(
    private val input: String,
) {

    companion object {

        private const val COLOURS = "roygbv"
        private const val OPTIMAL_ORDER = "rvbgyo"

        private fun distance(waypoints: String) = waypoints.zipWithNext { x, y ->
            if (x == y) {
                COLOURS.length
            } else {
                (COLOURS.indexOf(y) - COLOURS.indexOf(x)).mod(COLOURS.length)
            }
        }.sum()
    }

    private val waypoints = "r" + input.trim()

    fun partOne() = distance(waypoints)

    fun partTwo() = distance(
        waypoints.toCharArray()
            .sortedBy { OPTIMAL_ORDER.indexOf(it) }
            .joinToString("")
    )
}