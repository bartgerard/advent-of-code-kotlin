package aock2026


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("not solved yet")
class Year2026Day12Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day12(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 12, "example_1") | 0              | ""

        readFile(2026, 12)              | 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day12(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 12, "example_1") | 0              | ""

        readFile(2026, 12)              | 0              | ""
    }

}
