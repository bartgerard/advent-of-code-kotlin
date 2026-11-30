package aock2020


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2020Day19Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2020Day19(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2020, 19, "example_1") | 0              | ""

        readFile(2020, 19)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2020Day19(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2020, 19, "example_1") | 0              | ""

        readFile(2020, 19)              | 0              | ""
    }

}
