package shared.algorithm.cycle

/**
 * The states of a deterministic process that eventually repeats itself:
 * the states before [start] lead into the cycle, the [length] states from [start] onwards repeat forever.
 */
class Cycle<T>(
    val start: Int,
    val length: Int,
    private val states: List<T>,
) {
    companion object {
        /**
         * Applies [next] to [seed] until a state repeats. States are compared with equals/hashCode, so they should
         * be values (data classes, strings, immutable collections) that [next] does not mutate.
         */
        @JvmStatic
        fun <T> detect(
            seed: T,
            next: (T) -> T,
        ): Cycle<T> {
            val states = mutableListOf<T>()
            val indexByState = hashMapOf<T, Int>()
            var state = seed

            while (true) {
                val previousIndex = indexByState.putIfAbsent(state, states.size)

                if (previousIndex != null) {
                    return Cycle(previousIndex, states.size - previousIndex, states)
                }

                states += state
                state = next(state)
            }
        }
    }

    /**
     * The state after applying next [steps] times to the seed, e.g. cycle[1_000_000_000].
     */
    operator fun get(steps: Long): T {
        require(steps >= 0) { "steps should be positive" }

        val index = if (steps < start) steps else start + (steps - start) % length

        return states[index.toInt()]
    }
}
