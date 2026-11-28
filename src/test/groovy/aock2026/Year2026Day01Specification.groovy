package aock2026


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2026Day01Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day01(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 1, "example_1") | 0              | ""

        readFile(2026, 1)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day01(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 1, "example_1") | 0              | ""

        readFile(2026, 1)              | 0              | ""
    }

}
