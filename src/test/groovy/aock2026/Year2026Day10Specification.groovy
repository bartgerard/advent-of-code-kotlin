package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day10Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day10(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2026, 10, "example_1") | 48384          | "28 * 36 * 48 = 48384"

        readFile(2026, 10)              | 39510761472    | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day10(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2026, 10, "example_1") | 11424          | "21 * 16 * 34 = 11424"

        readFile(2026, 10)              | 951962700      | ""
    }

}
