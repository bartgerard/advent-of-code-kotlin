package shared.algorithm.bfs

import spock.lang.Specification

class BreadthFirstSearchSpecification extends Specification {

    def "distances"() {
        when:
        final result = BreadthFirstSearch.distances("A", { (edges[it] ?: []) })

        then:
        result == expectedResult

        where:
        edges                                  || expectedResult           | comment
        [:]                                    || [A: 0]                   | "no edges"
        [A: ["B"], B: ["C"]]                   || [A: 0, B: 1, C: 2]       | ""
        [A: ["B", "C"], B: ["C"]]              || [A: 0, B: 1, C: 1]       | "direct edge is shorter"
        [A: ["B"], B: ["A"]]                   || [A: 0, B: 1]             | "cycle"
        [A: ["B"], C: ["D"]]                   || [A: 0, B: 1]             | "unreachable vertices are absent"
    }

    def "shortest distance"() {
        when:
        final result = BreadthFirstSearch.shortestDistance("A", { it == end }, { (edges[it] ?: []) })

        then:
        result == expectedResult

        where:
        edges                     | end || expectedResult | comment
        [A: ["B"], B: ["C"]]      | "C" || 2              | ""
        [A: ["B"], B: ["C"]]      | "A" || 0              | "start is the end"
        [A: ["B", "C"], B: ["C"]] | "C" || 1              | ""
        [A: ["B"], B: ["A"]]      | "Z" || null           | "unreachable"
    }

    def "all pairs distances"() {
        when:
        final result = BreadthFirstSearch.allPairsDistances(vertices, { (edges[it] ?: []) })

        then:
        result == expectedResult

        where:
        vertices   | edges                                    || expectedResult                           | comment
        ["A"]      | [:]                                      || [A: [A: 0]]                              | "single vertex"
        ["A", "C"] | [A: ["B"], B: ["A", "C"], C: ["B"]]      || [A: [A: 0, C: 2], C: [C: 0, A: 2]]       | "walks through uninteresting vertices"
        ["A", "C"] | [A: ["B"], B: ["C"]]                     || [A: [A: 0, C: 2], C: [C: 0]]             | "directed: unreachable pairs are absent"
    }

    def "reachable"() {
        when:
        final result = BreadthFirstSearch.reachable(0, { it < 3 ? [it + 1] : [] })

        then:
        result == [0, 1, 2, 3] as Set
    }

}
