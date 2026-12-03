package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day22Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day22(input).partOne()

        then:
        result == expectedResult

        where:
        input                             | expectedResult | comment
        readFile(2022, 22, "example_1")   | 6032           | ""
        readFile(2022, 22, "example_gap") | 1016           | "wraps over the gap in the row"

        readFile(2022, 22)                | 146092         | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day22(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 22, "example_1") | 5031           | "1000 * 5 + 4 * 7 + 3 = 5031"

        readFile(2022, 22)              | 0              | ""
    }

}
