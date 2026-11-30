package aock2016


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2016Day15Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2016Day15(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2016, 15, "example_1") | 0              | ""

        readFile(2016, 15)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2016Day15(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2016, 15, "example_1") | 0              | ""

        readFile(2016, 15)              | 0              | ""
    }

}
