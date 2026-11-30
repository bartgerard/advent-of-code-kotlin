package aock2017


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2017Day12Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2017Day12(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 12, "example_1") | 0              | ""

        readFile(2017, 12)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2017Day12(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 12, "example_1") | 0              | ""

        readFile(2017, 12)              | 0              | ""
    }

}
