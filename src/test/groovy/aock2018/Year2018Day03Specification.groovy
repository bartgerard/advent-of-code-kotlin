package aock2018


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2018Day03Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2018Day03(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2018, 3, "example_1") | 4              | ""

        readFile(2018, 3)              | 96569          | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2018Day03(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2018, 3, "example_1") | 3              | ""

        readFile(2018, 3)              | 1023           | ""
    }

}
