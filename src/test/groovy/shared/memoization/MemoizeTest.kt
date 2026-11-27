package shared.memoization

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class MemoizeTest {

    @Test
    fun `computes each key once`() {
        var calls = 0
        val square = memoize<Int, Int> { _, n -> calls++; n * n }

        val results = listOf(square(3), square(3), square(4))

        assertEquals(listOf(9, 9, 16), results)
        assertEquals(2, calls)
        assertEquals(2, square.size)
    }

    @Test
    fun `recursive calls hit the cache`() {
        var calls = 0
        val fibonacci = memoize<Int, Long> { recurse, n ->
            calls++
            if (n < 2) n.toLong() else recurse(n - 1) + recurse(n - 2)
        }

        assertEquals(23416728348467685L, fibonacci(80))
        assertEquals(81, calls)
    }

    @Test
    fun `caches null results`() {
        var calls = 0
        val nothing = memoize<String, Int?> { _, _ -> calls++; null }

        nothing("a")
        nothing("a")

        assertEquals(1, calls)
    }

    @Test
    fun `detects cycles`() {
        val cyclic = memoize<Int, Int> { recurse, n -> recurse((n + 1) % 3) }

        val error = assertFailsWith<IllegalStateException> { cyclic(0) }

        assertEquals("cycle at 0", error.message)
        assertEquals("cycle at 1", assertFailsWith<IllegalStateException> { cyclic(1) }.message)
    }
}
