package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day23Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day23(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 23, "example_1") | 25             | "(5 x 6) - 5"
        readFile(2022, 23, "example_2") | 110            | ""

        readFile(2022, 23)              | 4195           | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day23(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 23, "example_1") | 4              | ""
        readFile(2022, 23, "example_2") | 20             | ""

        readFile(2022, 23)              | 1069           | ""
    }

}
