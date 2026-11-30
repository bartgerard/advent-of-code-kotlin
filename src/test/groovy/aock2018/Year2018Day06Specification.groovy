package aock2018


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2018Day06Specification extends Specification {

    def "partOne"() {
        when:
        final int result = new Year2018Day06(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2018, 6, "example_1") | 17             | ""

        readFile(2018, 6)              | 3293           | ""
    }

    def "partTwo"() {
        when:
        final int result = new Year2018Day06(input).partTwo(maxTotalDistance)

        then:
        result == expectedResult

        where:
        input                          | maxTotalDistance | expectedResult | comment
        readFile(2018, 6, "example_1") | 32               | 16             | ""

        readFile(2018, 6)              | 10000            | 45176          | ""
    }

}
