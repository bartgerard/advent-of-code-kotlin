package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day19Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day19(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 19, "example_1") | 33             | ""

        readFile(2022, 19)              | 1418           | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day19(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 19, "example_1") | 3472           | ""

        readFile(2022, 19)              | 4114           | ""
    }

}
