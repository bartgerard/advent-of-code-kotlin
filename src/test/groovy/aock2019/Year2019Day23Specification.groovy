package aock2019


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2019Day23Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2019Day23(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2019, 23, "example_1") | 0              | ""

        readFile(2019, 23)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2019Day23(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2019, 23, "example_1") | 0              | ""

        readFile(2019, 23)              | 0              | ""
    }

}
