package shared.geometry2d

import shared.spatial.Direction
import kotlin.math.absoluteValue

data class Point2dLong(
    val x: Long,
    val y: Long
) {
    operator fun plus(p: Point2dLong) = Point2dLong(x + p.x, y + p.y)
    operator fun times(p: Point2dLong) = Point2dLong(x * p.x, y * p.y)

    fun manhattan(p: Point2dLong) = (x - p.x).absoluteValue + (y - p.y).absoluteValue

    operator fun minus(p: Point2dLong) = Vector2dLong(x - p.x, y - p.y)

    operator fun plus(v: Vector2dLong) = Point2dLong(x + v.x, y + v.y)
    operator fun minus(v: Vector2dLong) = Point2dLong(x - v.x, y - v.y)

    operator fun plus(direction: Direction) = this + Vector2dInt.forDirection(direction)

    operator fun plus(v: Vector2dInt) = Point2dLong(x + v.x, y + v.y)

    fun neighbours(
        directions: List<Vector2dLong>
    ) = directions.map { this + it }

}