package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day24Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day24(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 24, "example_1") | 10             | "no waiting: 6 down + 4 right"
        readFile(2022, 24, "example_2") | 18             | ""

        readFile(2022, 24)              | 311            | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day24(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 24, "example_1") | 30             | "10 + 10 + 10"
        readFile(2022, 24, "example_2") | 54             | "18 + 23 + 13"

        readFile(2022, 24)              | 869            | ""
    }

}
