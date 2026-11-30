package aock2018


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2018Day20Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2018Day20(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2018, 20, "example_1") | 0              | ""

        readFile(2018, 20)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2018Day20(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2018, 20, "example_1") | 0              | ""

        readFile(2018, 20)              | 0              | ""
    }

}
