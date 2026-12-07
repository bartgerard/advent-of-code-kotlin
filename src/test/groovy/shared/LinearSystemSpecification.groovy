package shared

import spock.lang.Specification

class LinearSystemSpecification extends Specification {

    def "solve"() {
        when:
        final result = LinearSystem.parse(equations).solve(target)

        then:
        result?.toString() == expectedResult

        where:
        equations                                     | target || expectedResult | comment
        ["A = 5"]                                     | "A"    || "5"            | "known"
        ["A + A = 10"]                                | "A"    || "5"            | "repeated coefficient" // thank me later future me!
        ["2A = 1"]                                    | "A"    || "1 / 2"        | "fraction"
        ["A + B = 3", "A - B = 1"]                    | "A"    || "2"            | "two equations, two unknowns"
        ["A + B = 3", "A - B = 1"]                    | "B"    || "1"            | "two equations, two unknowns"
        ["A = 1", "2A = 2"]                           | "A"    || "1"            | "redundant equation"
        ["A + B = 3"]                                 | "A"    || null           | "underdetermined"
        ["A + B = 3", "A + B + C = 5"]                | "C"    || "2"            | "determined while others are not"
        ["A + B = 3", "A + B + C = 5"]                | "A"    || null           | "undetermined while others are"
        ["2J - H - W = 0", "2J - X - W = 0", "H = 7"] | "X"    || "7"            | "midpoints sharing an end"
        ["A = 1"]                                     | "Z"    || null           | "unknown variable"
    }

}
