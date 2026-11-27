package shared

import shared.geometry2d.LineSegment2dInt

// a x + b y + c = 0
data class LinearEquation2d(
    val a: Double,
    val b: Double,
    val c: Double
) {
    companion object {
        fun intersect(eq1: LinearEquation2d, eq2: LinearEquation2d): Pair<Double, Double>? {
            val determinant = eq1.a * eq2.b - eq2.a * eq1.b

            if (determinant == 0.0) {
                // Lines are parallel (or coincident)
                return null
            }

            val x = (eq1.b * eq2.c - eq2.b * eq1.c) / determinant
            val y = (eq2.a * eq1.c - eq1.a * eq2.c) / determinant

            return x to y
        }
    }

    constructor(a: Number, b: Number, c: Number) : this(a.toDouble(), b.toDouble(), c.toDouble())

    // y = (- a x - c) / b
    fun at(x: Double) = (-a * x - c) / b

    val slope get() = -a / b
    val intercept get() = -c / b

    fun toLinearFunction() = LinearFunction2d(slope, intercept)

    infix fun intersect(eq: LinearEquation2d) = intersect(this, eq)
}

data class LinearFunction2d(
    val m: Double,
    val y0: Double
) {
    companion object {
        fun from(line: LineSegment2dInt): LinearFunction2d = LinearFunction2d(line.slope(), line.yIntercept())

        // m1 x + y01 = m2 x + y02  =>  x = (y02 - y01) / (m1 - m2)
        fun intersect(f1: LinearFunction2d, f2: LinearFunction2d): Pair<Double, Double>? {
            val d = f1.m - f2.m

            if (d == 0.0) {
                return null
            }

            return ((f2.y0 - f1.y0) / d)
                .let { x -> x to f1.at(x) }
        }
    }

    constructor(m: Number, y0: Number) : this(m.toDouble(), y0.toDouble())

    // y = m x + y0
    fun at(x: Double) = m * x + y0

    val slope get() = m
    val intercept get() = y0

    // m x - y + y0 = 0
    fun toGeneralForm() = LinearEquation2d(m, -1.0, y0)

    infix fun intersect(f: LinearFunction2d) = intersect(this, f)
}