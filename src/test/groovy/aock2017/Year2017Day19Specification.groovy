package aock2017


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2017Day19Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2017Day19(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 19, "example_1") | 0              | ""

        readFile(2017, 19)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2017Day19(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2017, 19, "example_1") | 0              | ""

        readFile(2017, 19)              | 0              | ""
    }

}
