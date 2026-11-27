package shared.binary

import spock.lang.Specification

class BitMaskSpecification extends Specification {

    def "plus, minus and contains"() {
        when:
        final mask = BitMask.of([1, 3]) + 63 - 3

        then:
        mask.contains(1)
        !mask.contains(3)
        mask.contains(63)
        mask.size == 2
        mask.indices() == [1, 63]
    }

    def "empty"() {
        expect:
        new BitMask().isEmpty()
        !BitMask.of([0]).isEmpty()
    }

    def "set operations"() {
        given:
        final left = BitMask.of(leftIndices)
        final right = BitMask.of(rightIndices)

        expect:
        left.union(right).indices() == union
        left.intersect(right).indices() == intersection
        left.isDisjointWith(right) == disjoint

        where:
        leftIndices | rightIndices || union        | intersection | disjoint
        [0, 1]      | [2]          || [0, 1, 2]    | []           | true
        [0, 1]      | [1, 2]       || [0, 1, 2]    | [1]          | false
        []          | []           || []           | []           | true
    }

    def "index out of range"() {
        when:
        BitMask.of([index])

        then:
        thrown(IllegalArgumentException)

        where:
        index << [-1, 64]
    }

    def "all subsets"() {
        expect:
        BitMask.allSubsets(2).iterator().toList()*.indices() == [[], [0], [1], [0, 1]]
    }

    def "universe maps elements to masks and back"() {
        given:
        final universe = new BitMaskUniverse(["AA", "BB", "CC"])

        when:
        final mask = universe.add(universe.maskOf(["CC"]), "AA")

        then:
        universe.elementsOf(mask) == ["AA", "CC"]
        universe.contains(mask, "AA")
        !universe.contains(mask, "BB")
        universe.all.size == 3
        universe.allSubsets().iterator().toList().size() == 8
    }

    def "universe rejects unknown elements"() {
        when:
        new BitMaskUniverse(["AA"]).indexOf("ZZ")

        then:
        thrown(IllegalArgumentException)
    }

}
