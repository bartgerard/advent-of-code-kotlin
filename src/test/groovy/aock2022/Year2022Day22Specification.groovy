package aock2022


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2022Day22Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2022Day22(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 22, "example_1") | 0              | ""

        readFile(2022, 22)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2022Day22(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2022, 22, "example_1") | 0              | ""

        readFile(2022, 22)              | 0              | ""
    }

}
