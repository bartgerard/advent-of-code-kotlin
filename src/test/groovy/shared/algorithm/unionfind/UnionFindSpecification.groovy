package shared.algorithm.unionfind

import spock.lang.Specification

class UnionFindSpecification extends Specification {

    def "starts with singleton sets"() {
        when:
        final unionFind = new UnionFind(["a", "b", "c"])

        then:
        unionFind.size == 3
        unionFind.setCount == 3
        !unionFind.connected("a", "b")
        unionFind.sizeOf("a") == 1
    }

    def "union merges sets"() {
        given:
        final unionFind = new UnionFind(["a", "b", "c", "d"])

        when:
        final merged = [
                unionFind.union("a", "b"),
                unionFind.union("c", "d"),
                unionFind.union("b", "d"),
                unionFind.union("a", "c")
        ]

        then:
        merged == [true, true, true, false]
        unionFind.setCount == 1
        unionFind.connected("a", "d")
        unionFind.sizeOf("c") == 4
        unionFind.find("a") == unionFind.find("d")
    }

    def "adds unknown elements on first use"() {
        given:
        final unionFind = new UnionFind()

        when:
        unionFind.union(1, 2)
        unionFind.find(3)

        then:
        unionFind.contains(3)
        !unionFind.contains(4)
        unionFind.size == 3
        unionFind.setCount == 2
    }

    def "sets"() {
        given:
        final unionFind = new UnionFind(1..6)

        when:
        unionFind.union(1, 2)
        unionFind.union(2, 3)
        unionFind.union(5, 6)

        then:
        unionFind.sets() as Set == [[1, 2, 3] as Set, [4] as Set, [5, 6] as Set] as Set
    }

}
