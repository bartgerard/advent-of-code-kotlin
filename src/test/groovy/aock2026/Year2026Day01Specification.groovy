package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day01Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day01(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 1, "example_1") | 186276         | ""

        readFile(2026, 1)              | 118738980      | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day01(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 1, "example_1") | 193050         | ""

        readFile(2026, 1)              | 151461720      | ""
    }

}
