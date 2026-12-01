package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day21Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day21(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 21, "example_1") | 152            | ""

        readFile(2022, 21)              | 43699799094202 | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day21(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 21, "example_1") | 301            | ""

        readFile(2022, 21)              | 3375719472770  | ""
    }

}
