package aock2021


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2021Day25Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2021Day25(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2021, 25, "example_1") | 58             | ""

        readFile(2021, 25)              | 378            | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2021Day25(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2021, 25, "example_1") | 0              | ""

        readFile(2021, 25)              | 0              | ""
    }

}
