package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day04Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day04(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 4, "example_1") | 16             | "3 + 2 + 5 + 4 + 1 + 1"

        readFile(2026, 4)              | 7956           | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day04(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 4, "example_2") | 16             | ""

        readFile(2026, 4)              | 1768           | ""
    }

}
