package shared.memoization

class Memoized<K, V>(
    private val compute: (recurse: (K) -> V, key: K) -> V
) : (K) -> V {
    private val cache = MemoCache<K, V>()

    val size: Int get() = cache.size

    override fun invoke(key: K): V = cache.getOrCompute(key) { compute(this, key) }
}

fun <K, V> memoize(
    compute: (recurse: (K) -> V, key: K) -> V
) = Memoized(compute)

fun <K, V> memoize(
    start: K,
    compute: (recurse: (K) -> V, key: K) -> V
): V = Memoized(compute)(start)
