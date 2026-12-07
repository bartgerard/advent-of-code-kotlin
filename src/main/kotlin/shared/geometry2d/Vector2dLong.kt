package shared.geometry2d

import shared.toLongs
import kotlin.math.sqrt

data class Vector2dLong(
    val x: Long,
    val y: Long
) {

    companion object {

        fun parse(coordinate: String) = Vector2dLong(coordinate.toLongs())

    }

    constructor(coordinates: List<Long>) : this(coordinates[0], coordinates[1])

    operator fun plus(v: Vector2dLong) = Vector2dLong(x + v.x, y + v.y)
    operator fun minus(v: Vector2dLong) = Vector2dLong(x - v.x, y - v.y)
    operator fun times(scalar: Long) = Vector2dLong(x * scalar, y * scalar)

    fun length() = sqrt((this.x * this.x + this.y * this.y).toDouble())

    fun dot(v: Vector2dLong) = x * v.x + y * v.y
    fun cross(v: Vector2dLong) = x * v.y - y * v.x // fictional z

}
