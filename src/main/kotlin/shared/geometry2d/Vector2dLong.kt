package shared.geometry2d

import kotlin.math.sqrt

data class Vector2dLong(
    val x: Long,
    val y: Long
) {

    operator fun times(scalar: Long) = Vector2dLong(x * scalar, y * scalar)

    fun length() = sqrt((this.x * this.x + this.y * this.y).toDouble())

    fun dot(v: Vector2dLong) = x * v.x + y * v.y
    fun cross(v: Vector2dLong) = x * v.y - y * v.x // fictional z

}
