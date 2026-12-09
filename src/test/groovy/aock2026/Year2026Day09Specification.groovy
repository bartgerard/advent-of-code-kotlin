package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day09Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day09(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 9, "example_1") | 290521         | ""
        readFile(2026, 9, "example_2") | 50104          | ""
        readFile(2026, 9, "example_3") | 1853455        | ""

        readFile(2026, 9)              | 8070255489     | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day09(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 9, "example_1") | 662985         | ""
        readFile(2026, 9, "example_2") | 50104          | ""
        readFile(2026, 9, "example_3") | 2663193        | ""

        readFile(2026, 9)              | 8748173892     | ""
    }

}
