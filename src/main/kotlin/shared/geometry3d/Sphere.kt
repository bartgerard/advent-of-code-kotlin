package shared.geometry3d

import kotlin.math.PI

data class Sphere(
    val center: Point3dDouble = Point3dDouble.ZERO,
    val radius: Double
) {
    fun diameter() = radius * 2
    fun area() = PI * radius * radius * 4
    fun volume() = (PI * radius * radius * radius * 4) / 3
}