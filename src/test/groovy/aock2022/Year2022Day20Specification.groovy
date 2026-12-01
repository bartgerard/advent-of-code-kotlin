package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day20Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day20(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 20, "example_1") | 3              | ""

        readFile(2022, 20)              | 2203           | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day20(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 20, "example_1") | 1623178306     | ""

        readFile(2022, 20)              | 6641234038999  | ""
    }

}
