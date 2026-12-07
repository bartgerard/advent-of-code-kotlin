package shared

/*
typealias Formula<N, V> = (Map<N, V>) -> V

data class Equation<N, V>(
    val formulas: Map<N, Formula<N, V>>,
) {
    val variables: Set<N> = formulas.keys

    fun unknowns(known: Set<N>): Set<N> = variables - known

    fun solveFor(
        variable: N,
        values: Map<N, V>,
    ): V = formulas.getValue(variable)(values)
}
 */

class EquationGraph<N, V>(
    val equations: List<Equation<N, V>>,
) {
    fun calculationOrder(
        known: Set<N>,
        target: N,
    ): List<Step<N, V>>? {
        val exploredSteps = explore(known, target)

        if (target !in known && exploredSteps.none { it.unknown == target }) {
            return null
        }

        return stepsLeadingTo(target, exploredSteps)
    }

    fun solve(
        values: Map<N, V>,
        target: N,
    ): V? = calculationOrder(values.keys, target)
        ?.fold(values) { known, step -> known + (step.unknown to step.calculate(known)) }
        ?.getValue(target)

    private tailrec fun explore(
        known: Set<N>,
        target: N,
        exploredSteps: List<Step<N, V>> = emptyList(),
    ): List<Step<N, V>> {
        val nextRound = equations
            .mapNotNull { equation -> (equation.variables - known).singleOrNull()?.let { Step(equation, it) } }
            .distinctBy { it.unknown }

        if (target in known || nextRound.isEmpty()) {
            return exploredSteps
        }

        return explore(
            known + nextRound.map { it.unknown },
            target,
            exploredSteps + nextRound
        )
    }

    private fun stepsLeadingTo(
        target: N,
        exploredSteps: List<Step<N, V>>,
    ): List<Step<N, V>> = exploredSteps
        .asReversed()
        .fold(setOf(target) to emptyList<Step<N, V>>()) { (needed, order), step ->
            if (step.unknown in needed) {
                (needed + step.inputs) to (listOf(step) + order)
            } else {
                needed to order
            }
        }
        .second

    companion object {
        @JvmStatic
        fun parse(equations: List<String>) = EquationGraph(equations.map(::parseEquation))

        // WARNING for future me! Currently only SUM.
        private fun parseEquation(equation: String): Equation<String, Long> {
            val (left, total) = equation.split(" = ")
            val terms = left.split(" + ")

            return Sum(terms, total)
        }
    }
}

interface Equation<N, V> {
    val variables: Set<N>

    fun solveFor(
        unknown: N,
        values: Map<N, V>,
    ): V
}

data class Step<N, V>(
    val equation: Equation<N, V>,
    val unknown: N,
) {
    val inputs: Set<N> = equation.variables - unknown

    fun calculate(values: Map<N, V>): V = equation.solveFor(unknown, values)
}

data class Sum<N>(
    val terms: List<N>,
    val total: N,
) : Equation<N, Long> {
    override val variables: Set<N> = (terms + total).toSet()

    override fun solveFor(
        unknown: N,
        values: Map<N, Long>,
    ): Long = if (unknown == total) {
        terms.sumOf { values.getValue(it) }
    } else {
        values
            .getValue(total) - (terms - unknown)
            .sumOf { values.getValue(it) }
    }
}
