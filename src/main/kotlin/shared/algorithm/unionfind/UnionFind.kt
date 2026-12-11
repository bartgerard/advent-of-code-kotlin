package shared.algorithm.unionfind

/**
 * aka Disjoint-Set Data Structure
 * Disjoint sets with path compression and union by size. Unknown elements are added as singleton sets on first use.
 */
class UnionFind<E>(
    elements: Iterable<E> = emptyList()
) {
    private val parents = mutableMapOf<E, E>()
    private val sizes = mutableMapOf<E, Int>()

    var setCount: Int = 0
        private set

    val size: Int get() = parents.size

    init {
        elements.forEach(::add)
    }

    operator fun contains(element: E): Boolean = element in parents

    fun add(element: E) {
        if (element in parents) {
            return
        }
        parents[element] = element
        sizes[element] = 1
        setCount++
    }

    fun find(element: E): E {
        add(element)
        return root(element)
    }

    fun union(a: E, b: E): Boolean {
        val rootA = find(a)
        val rootB = find(b)
        if (rootA == rootB) {
            return false
        }
        val (large, small) = if (sizes.getValue(rootA) >= sizes.getValue(rootB)) rootA to rootB else rootB to rootA
        parents[small] = large
        sizes[large] = sizes.getValue(large) + sizes.getValue(small)
        setCount--
        return true
    }

    fun connected(a: E, b: E): Boolean = find(a) == find(b)

    fun sizeOf(element: E): Int = sizes.getValue(find(element))

    fun sets(): List<Set<E>> = parents.keys.groupBy(::find).values.map { it.toSet() }

    private fun root(element: E): E {
        val parent = parents.getValue(element)
        if (parent == element) {
            return element
        }
        return root(parent).also { parents[element] = it }
    }
}
