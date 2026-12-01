package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day18Specification extends Specification {

    def "partOne"() {
        when:
        final Long result = new Year2022Day18(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 18, "example_1") | 10             | ""
        readFile(2022, 18, "example_2") | 64             | ""

        readFile(2022, 18)              | 3662           | ""
    }

    def "partTwo"() {
        when:
        final Long result = new Year2022Day18(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 18, "example_1") | 10             | ""
        readFile(2022, 18, "example_2") | 58             | ""

        readFile(2022, 18)              | 2060           | ""
    }

}
