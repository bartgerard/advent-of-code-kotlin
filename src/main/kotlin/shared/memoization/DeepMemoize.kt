package shared.memoization

class DeepMemoized<K, V>(
    private val compute: suspend DeepRecursiveScope<K, V>.(K) -> V
) : (K) -> V {
    private val cache = MemoCache<K, V>()

    private val function = DeepRecursiveFunction { key ->
        cache.getOrCompute(key) { this.compute(key) }
    }

    val size: Int get() = cache.size

    override fun invoke(key: K): V = function(key)
}

suspend fun <K, V> DeepRecursiveScope<K, V>.recurse(key: K): V = callRecursive(key)

fun <K, V> deepMemoize(
    compute: suspend DeepRecursiveScope<K, V>.(K) -> V
) = DeepMemoized(compute)

fun <K, V> deepMemoize(
    start: K,
    compute: suspend DeepRecursiveScope<K, V>.(K) -> V
): V = DeepMemoized(compute)(start)
