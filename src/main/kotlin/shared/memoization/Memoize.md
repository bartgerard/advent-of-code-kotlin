# Memoize

## Original

```kotlin
fun fibonacci(
    n: Int,
    memory: MutableMap<Int, Long> = mutableMapOf()
): Long = memory.getOrPut(n) {
    if (n < 2) n.toLong() else fibonacci(n - 1, memory) + fibonacci(n - 2, memory)
}
```

## Alternative

```kotlin
fun fibonacci(n: Int): Long = memoize(n) { recurse, k ->
    if (k < 2) k.toLong() else recurse(k - 1) + recurse(k - 2)
}
```

## Deep recursion

Use `deepMemoize` when the recursion is thousands of calls deep (stack overflow). Slower, so only when needed.

```kotlin
val steps: Long = deepMemoize(1_000_000) { n -> if (n == 0) 0L else 1L + recurse(n - 1) }
```
