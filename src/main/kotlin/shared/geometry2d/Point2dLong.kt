package shared.geometry2d

import shared.spatial.Direction
import shared.toLongs
import kotlin.math.absoluteValue

data class Point2dLong(
    val x: Long,
    val y: Long
) {
    companion object {

        fun parse(coordinate: String) = Point2dLong(coordinate.toLongs())

    }

    constructor(coordinates: List<Long>) : this(coordinates[0], coordinates[1])

    operator fun plus(p: Point2dLong) = Point2dLong(x + p.x, y + p.y)
    operator fun times(p: Point2dLong) = Point2dLong(x * p.x, y * p.y)

    fun manhattan(p: Point2dLong) = (x - p.x).absoluteValue + (y - p.y).absoluteValue

    operator fun minus(p: Point2dLong) = Vector2dLong(x - p.x, y - p.y)

    operator fun plus(v: Vector2dLong) = Point2dLong(x + v.x, y + v.y)
    operator fun minus(v: Vector2dLong) = Point2dLong(x - v.x, y - v.y)

    operator fun plus(direction: Direction) = this + Vector2dInt.forDirection(direction)

    operator fun plus(v: Vector2dInt) = Point2dLong(x + v.x, y + v.y)

    fun midpoint(p: Point2dLong): Point2dLong {
        require((x + p.x) % 2 == 0L && (y + p.y) % 2 == 0L) { "No exact midpoint between $this and $p" }
        return Point2dLong((x + p.x) / 2, (y + p.y) / 2)
    }

    fun neighbours(
        directions: List<Vector2dLong>
    ) = directions.map { this + it }

}