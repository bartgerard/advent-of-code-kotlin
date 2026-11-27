package shared.memoization

internal class MemoCache<K, V> {
    private val values = mutableMapOf<K, V>()
    private val inProgress = mutableSetOf<K>()

    val size: Int get() = values.size

    fun start(key: K) = check(inProgress.add(key)) { "cycle at $key" }

    fun finish(key: K) {
        inProgress -= key
    }

    inline fun getOrCompute(key: K, compute: () -> V): V {
        if (key in values) {
            return values.getValue(key)
        }

        start(key)

        try {
            return compute().also {
                values[key] = it
            }
        } finally {
            finish(key)
        }
    }
}
