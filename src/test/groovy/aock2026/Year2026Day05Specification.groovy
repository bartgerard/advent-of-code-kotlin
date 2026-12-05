package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day05Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day05(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 5, "example_1") | 4268           | ""

        readFile(2026, 5)              | 18827          | ""

        "[1]"                          | 111            | "experiment" // previous version resulted in the incorrect value 123 (== 0 + 1 + 11 + 111)
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day05(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 5, "example_1") | 35332647       | ""

        readFile(2026, 5)              | 40752998       | ""

        "[1]"                          | 1234           | "experiment: 1 + 11 + 111 + 1111"
    }

}
