package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day11Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day11(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2026, 11, "example_1") | 3545           | ""

        readFile(2026, 11)              | 8326563        | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day11(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult  | comment
        readFile(2026, 11, "example_1") | 40              | ""

        readFile(2026, 11)              | 133540831879376 | ""
    }

}
