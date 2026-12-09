package shared

import shared.range.length
import shared.range.toLongRange
import kotlin.math.absoluteValue

/**
 * Throws an [ArithmeticException] when the result does not fit in a Long (n > 20).
 */
fun factorial(n: Long) = (1..n).fold(1L, Math::multiplyExact)

/**
 * Multiplicative formula: every intermediate result is itself a binomial coefficient, so the division is exact
 * and, unlike n! / (k! (n - k)!), it does not overflow for n > 20.
 */
fun combinations(k: Long, n: Long): Long {
    require(0 <= k) { "k should be positive" }
    require(k <= n) { "k should be smaller or equal to n" }

    // return factorial(n) / (factorial(k) * factorial(n - k))
    return (0..<minOf(k, n - k))
        .fold(1L) { result, i -> Math.multiplyExact(result, n - i) / (i + 1) }
}

fun simplex(k: Long, n: Long) = combinations(k, n + k)

//                          0
//
//           *              1 (+1)
//          / \
//         *   *            3 (+2)
//        / \ / \
//       *   *   *          6 (+3)
//      / \ / \ / \
//     *   *   *   *       10 (+4)
//    / \ / \ / \ / \
//   *   *   *   *   *     15 (+5)
//  / \ / \ / \ / \ / \
// *   *   *   *   *   *   21 (+6)
//
fun triangular(n: Int) = n * (n + 1) / 2
fun triangular(n: Long) = n * (n + 1) / 2

fun binomial(n: Int, k: Int): Long {
    if (k !in 0..n) {
        return 0L
    }

    val k = minOf(k, n - k)
    var result = 1L

    for (i in 0 until k) {
        result = result * (n - i) / (i + 1)
    }

    return result
}

//
//           1             [1]
//          / \
//         1   1           [1, 1]
//        / \ / \
//       1   2   1         [1, 2, 1]
//      / \ / \ / \
//     1   3   3   1       [1, 3, 3, 1]
//    / \ / \ / \ / \
//   1   4   6   4   1     [1, 4, 6, 4, 1]
//  / \ / \ / \ / \ / \
// 1   5  10  10   5   1   [1, 5, 10, 10, 5, 1]
//
fun binomialRow(n: Int) = (0..n).map { binomial(n, it) }

fun primeFactors(value: Long): Map<Long, Int> {
    val powerByPrimeFactor: MutableMap<Long, Int> = HashMap()

    var absNumber = value.absoluteValue

    var factor = 2L
    while (factor * factor <= absNumber) {
        while (absNumber % factor == 0L) {
            val power = powerByPrimeFactor[factor] ?: 0
            powerByPrimeFactor[factor] = power + 1
            absNumber /= factor
        }
        factor++
    }

    // what remains is a prime larger than the square root of the original value
    if (absNumber > 1) {
        powerByPrimeFactor[absNumber] = (powerByPrimeFactor[absNumber] ?: 0) + 1
    }

    return powerByPrimeFactor
}

// least common multiple
fun lcm(values: List<Long>) = lcm(values.toLongArray())

/*
fun lcm(values: LongArray): Long {
    val maxPowerByPrimeFactor = values.asSequence().map { primeFactors(it) }.flatMap { it.entries }.groupBy { it.key }
        .mapValues { (_, values) -> values.maxOf { it.value } }

    return maxPowerByPrimeFactor.map { it.key.toDouble().pow(it.value).toLong() }
        .product()// { x: Long, y: Long -> x * y }
}
 */

fun lcm(values: LongArray): Long = values.fold(1L) { acc, value -> lcm(acc, value) }

fun lcm(x: Long, y: Long): Long = if (x == 0L || y == 0L) 0L else Math.multiplyExact(x / gcd(x, y), y).absoluteValue

// greatest common divisor, always non-negative
tailrec fun gcd(x: Long, y: Long): Long = if (y == 0L) {
    x.absoluteValue
} else {
    gcd(y, x % y)
}

tailrec fun gcd(x: Int, y: Int): Int = if (y == 0) {
    x.absoluteValue
} else {
    gcd(y, x % y)
}

fun Iterable<Long>.gcd(): Long = reduce { acc, value -> gcd(acc, value) }

fun sum(range: IntRange) = sum(range.toLongRange())

fun sum(range: LongRange): Long = if (range.isEmpty()) 0L else (range.first + range.last) * range.length() / 2

/**
 * Identical to ceil(a / b.toDouble()).toLong(), but without the need to switch to doubles.
 */
//fun ceilDiv(a: Long, b: Long) = (a + b - 1) / b

//fun Int.floorMod(divisor: Int): Int = Math.floorMod(this, divisor)