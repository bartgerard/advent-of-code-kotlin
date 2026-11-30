package aock2018

import shared.geometry2d.Point2dInt
import shared.geometry2d.Rectangle2dInt

data class Year2018Day06(
    private val coordinates: List<Point2dInt>
) {
    constructor(input: String) : this(
        input.lines()
            .map { line ->
                line.split(", ")
                    .let { (x, y) -> Point2dInt(x.toInt(), y.toInt()) }
            }
    )

    private val bounds = Rectangle2dInt.surrounding(coordinates)

    fun partOne(): Int {
        val owners = bounds.points().associateWith { closestCoordinate(it) }
        val infinite = owners.filterKeys { it.isOnEdgeOf(bounds) }.values.toSet()
        return owners.values
            .filterNotNull()
            .filterNot { it in infinite }
            .groupingBy { it }
            .eachCount()
            .values
            .max()
    }

    fun partTwo(maxTotalDistance: Int): Int {
        val margin = maxTotalDistance / coordinates.size
        val searchArea = Rectangle2dInt(
            bounds.x.first - margin..bounds.x.last + margin,
            bounds.y.first - margin..bounds.y.last + margin,
        )
        return searchArea.points().count { point ->
            coordinates.sumOf { it.manhattan(point) } < maxTotalDistance
        }
    }

    private fun closestCoordinate(point: Point2dInt): Point2dInt? {
        val byDistance = coordinates.groupBy { it.manhattan(point) }
        val closest = byDistance.getValue(byDistance.keys.min())
        return closest.singleOrNull()
    }
}

private fun Point2dInt.isOnEdgeOf(bounds: Rectangle2dInt) =
    x == bounds.x.first || x == bounds.x.last || y == bounds.y.first || y == bounds.y.last
