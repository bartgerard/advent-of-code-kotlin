package aock2017


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2017Day17Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2017Day17(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 17, "example_1") | 0              | ""

        readFile(2017, 17)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2017Day17(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 17, "example_1") | 0              | ""

        readFile(2017, 17)              | 0              | ""
    }

}
