package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day06Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day06(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 6, "example_1") | 6              | ""

        readFile(2026, 6)              | 1024           | ""
    }

    def "partTwo"() {
        when:
        final String result = new Year2026Day06(input).partTwo(coordinates, light)

        then:
        result == expectedResult

        where:
        input                          | coordinates                 | light || expectedResult | comment
        readFile(2026, 6, "example_1") | ["11,20", "10,22", "12,20"] | 7     || "12,22"        | ""

        readFile(2026, 6)              | ["47,30", "29,59", "56,35"] | 2026  || "34,52"        | ""
    }

}
