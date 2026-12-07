package shared

import spock.lang.Specification

class EquationGraphSpecification extends Specification {

    def "calculation order"() {
        when:
        final result = EquationGraph.parse(equations).calculationOrder(known as Set, target)

        then:
        // *. spread operator
        result*.unknown == expectedOrder

        where:
        equations                            | known      | target || expectedOrder   | comment
        []                                   | ["A"]      | "A"    || []              | "target already known"
        ["A = B", "B = C"]                   | ["A"]      | "C"    || ["B", "C"]      | "chain"
        ["A = B", "B = C"]                   | ["C"]      | "A"    || ["B", "A"]      | "chain backwards"
        ["A = B", "B = C", "A = D"]          | ["A"]      | "C"    || ["B", "C"]      | "skips unneeded equations"
        ["A = B", "B = C", "C = D", "A = D"] | ["A"]      | "D"    || ["D"]           | "shortest chain"
        ["A = B", "A = C", "B + C = D"]      | ["A"]      | "D"    || ["B", "C", "D"] | "multiple inputs"
        ["A + B = C"]                        | ["A", "B"] | "C"    || ["C"]           | "solve for the result"
        ["A + B = C"]                        | ["A", "C"] | "B"    || ["B"]           | "solve for a term"
        ["A + B = C", "C = D"]               | ["A", "D"] | "B"    || ["C", "B"]      | "solve for a term via another equation"
        ["A + B = C"]                        | ["A"]      | "C"    || null            | "two unknowns"
        ["A = B", "B = C", "C = A"]          | ["A"]      | "C"    || ["C"]           | "cycle"
        ["A = B"]                            | ["A"]      | "Z"    || null            | "unreachable"
    }

    def "solve"() {
        when:
        final result = EquationGraph.parse(equations).solve(values, target)

        then:
        result == expectedResult

        where:
        equations              | values         | target || expectedResult | comment
        []                     | [A: 1L]        | "A"    || 1L             | "target already known"
        ["A = B"]              | [B: 1L]        | "A"    || 1L             | "equals"
        ["A + B = C"]          | [A: 1L, B: 2L] | "C"    || 3L             | "solve for the result"
        ["A + B = C"]          | [A: 1L, C: 3L] | "B"    || 2L             | "solve for a term"
        ["A + B = C", "C = D"] | [A: 1L, D: 5L] | "B"    || 4L             | "solve for a term via another equation"
        ["A + B = C"]          | [A: 1L]        | "C"    || null           | "two unknowns"
    }

}
