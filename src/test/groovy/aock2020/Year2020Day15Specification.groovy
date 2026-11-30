package aock2020


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2020Day15Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2020Day15(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2020, 15, "example_1") | 0              | ""

        readFile(2020, 15)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2020Day15(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2020, 15, "example_1") | 0              | ""

        readFile(2020, 15)              | 0              | ""
    }

}
