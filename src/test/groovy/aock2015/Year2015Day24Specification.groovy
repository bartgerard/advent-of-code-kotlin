package aock2015


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2015Day24Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2015Day24(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2015, 24, "example_1") | 0              | ""

        readFile(2015, 24)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2015Day24(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2015, 24, "example_1") | 0              | ""

        readFile(2015, 24)              | 0              | ""
    }

}
