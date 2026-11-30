package aock2018


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2018Day04Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2018Day04(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2018, 4, "example_1") | 240            | "10 * 24 = 240"

        readFile(2018, 4)              | 73646          | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2018Day04(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2018, 4, "example_1") | 4455           | "99 * 45 = 4455"

        readFile(2018, 4)              | 4727           | ""
    }

}
