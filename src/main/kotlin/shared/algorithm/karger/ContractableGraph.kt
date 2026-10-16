package shared.algorithm.karger

// Karger
// https://en.wikipedia.org/wiki/Karger%27s_algorithm
data class ContractableGraph(
    val vertices: MutableMap<String, Vertices<String>>,
    val edges: MutableList<Edge<String>>
) {
    constructor(edges: List<Edge<String>>) : this(
        edges.asSequence()
            .flatMap { it.vertices() }
            .distinct()
            .associateWith { Vertices.of(it) }
            .toMutableMap(),
        edges.toMutableList()
    )

    private fun contract(edge: Edge<String>) {
        val (v1, v2) = edge

        vertices.getValue(v1).vertices.addAll(vertices.getValue(v2).vertices)
        vertices -= v2

        val impactedEdges = edges.filter { it.contains(v2) }
        edges.removeAll(impactedEdges)

        val newEdges = impactedEdges.flatMap { it.vertices() }
            .filter { it != v1 && it != v2 }
            .map { Edge(v1, it) }

        edges += newEdges
    }

    // Karger's algorithm
    fun kargerMinimumCut() {
        while (vertices.keys.size > 2) {
            val edge = edges.random()
            contract(edge)
        }
    }

    fun between(v1: String, v2: String) {
        val remaining = mutableListOf(v1)
        mutableSetOf<Edge<String>>()

        while (remaining.isNotEmpty()) {
            vertices[remaining.removeFirst()]
            //vertex.edges
        }
    }

    fun findEdgesFor(vertex: String) = edges.filter { it.contains(vertex) }
    fun findNeighbours(vertex: String) = findEdgesFor(vertex)
        .map { edge -> edge.vertices().first { it != vertex } }

    fun toInputString() = edges.joinToString("\n") { it.toString() }
}

