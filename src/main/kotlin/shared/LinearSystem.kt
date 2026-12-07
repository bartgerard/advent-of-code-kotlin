package shared

import org.apache.commons.math3.fraction.BigFraction
import java.math.BigInteger

// I must not fall back to Z3 this time. :-)
class LinearSystem<N>(
    equations: List<LinearEquation<N>>,
) {

    companion object {
        @JvmStatic
        fun parse(
            equations: List<String>
        ): LinearSystem<String> = LinearSystem(equations.map { LinearEquation.parse(it) })
    }

    private val reduced: Map<N, LinearEquation<N>> = equations.fold(emptyMap(), ::addToReduced)

    fun solve(target: N) = reduced[target]
        ?.takeIf { it.coefficients.keys == setOf(target) }
        ?.constant

    private fun addToReduced(
        reduced: Map<N, LinearEquation<N>>,
        equation: LinearEquation<N>,
    ): Map<N, LinearEquation<N>> {
        val remaining = reduced.entries.fold(equation) { row, (pivot, pivotRow) ->
            row.eliminate(pivot, pivotRow)
        }

        // Gauss-eliminatie / Gaussian elimination
        val pivot = remaining.coefficients.keys.firstOrNull() ?: return reduced
        val normalised = remaining / remaining.coefficients.getValue(pivot)

        return reduced.mapValues { (_, row) -> row.eliminate(pivot, normalised) } + (pivot to normalised)
    }
}

data class LinearEquation<N>(
    val coefficients: Map<N, BigFraction>,
    val constant: BigFraction,
) {
    companion object {

        private val TERM = Regex("""(?<coefficient>[+-]?\d*(?:/\d+)?)\s*(?<variable>[A-Za-z]\w*)""")

        private fun format(
            fraction: BigFraction
        ) = if (fraction.denominator == BigInteger.ONE) {
            "${fraction.numerator}"
        } else {
            "${fraction.numerator}/${fraction.denominator}"
        }

        fun parse(
            equation: String
        ): LinearEquation<String> {
            val (left, right) = equation.split(" = ")

            return LinearEquation(
                parseTerms(left),
                parseFraction(right)
            )
        }

        private fun parseTerms(
            left: String
        ) = TERM.findAll(left)
            .map { term ->
                val (coefficient, variable) = term.destructured

                val size = parseFraction(
                    when (coefficient) {
                        "", "+" -> "1"
                        "-" -> "-1"
                        else -> coefficient
                    }
                )

                variable to size
            }
            .groupingBy { (variable, _) -> variable }
            .fold(BigFraction.ZERO) { sum, (_, coefficient) ->
                sum.add(coefficient)
            }
            .filterValues { it != BigFraction.ZERO }

        private fun parseFraction(
            text: String
        ) = text
            .trim()
            .split("/")
            .map(::BigInteger)
            .let { parts ->
                BigFraction(
                    parts[0],
                    parts.getOrElse(1) { BigInteger.ONE }
                )
            }

    }

    fun eliminate(
        variable: N,
        pivotRow: LinearEquation<N>,
    ): LinearEquation<N> {
        val factor = coefficients[variable] ?: return this

        return this - pivotRow * factor
    }

    operator fun minus(
        other: LinearEquation<N>
    ) = LinearEquation(
        (coefficients.keys + other.coefficients.keys)
            .associateWith { coefficient(it).subtract(other.coefficient(it)) }
            .filterValues { it != BigFraction.ZERO },
        constant.subtract(other.constant),
    )

    operator fun times(
        factor: BigFraction
    ) = LinearEquation(
        coefficients.mapValues { (_, coefficient) -> coefficient.multiply(factor) },
        constant.multiply(factor),
    )

    operator fun div(
        divisor: BigFraction
    ) = times(divisor.reciprocal())

    private fun coefficient(
        variable: N
    ) = coefficients[variable] ?: BigFraction.ZERO

    override fun toString(): String {
        val terms = coefficients
            .filterValues { it != BigFraction.ZERO }
            .map { (variable, coefficient) ->
                term(variable, coefficient)
            }

        val left = terms
            .mapIndexed { index, term ->
                if (index == 0) {
                    term.removePrefix("+")
                } else {
                    term
                }
            }
            .joinToString(" ")
            .ifEmpty { "0" }

        return "$left = ${format(constant)}"
    }

    private fun term(
        variable: N,
        coefficient: BigFraction,
    ): String {
        val sign = if (coefficient < BigFraction.ZERO) "-" else "+"
        val size = coefficient.abs()

        val factor = when {
            size == BigFraction.ONE -> ""
            size.denominator == BigInteger.ONE -> format(size)
            else -> "(${format(size)})"
        }

        return "$sign$factor$variable"
    }

}
