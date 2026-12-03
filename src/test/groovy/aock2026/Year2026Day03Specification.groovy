package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day03Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day03(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 3, "example_1") | 1              | ""
        readFile(2026, 3, "example_2") | 2              | ""
        readFile(2026, 3, "example_3") | 5              | ""
        readFile(2026, 3, "example_4") | 30             | ""

        readFile(2026, 3)              | 275            | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day03(input).partTwo()

        then:
        result == expectedResult

        where:
        input                           | expectedResult | comment
        readFile(2026, 3, "example_1")  | 1              | ""
        readFile(2026, 3, "example_2")  | 2              | ""
        readFile(2026, 3, "example_5")  | 1              | ""
        readFile(2026, 3, "example_6")  | 1              | ""
        readFile(2026, 3, "example_7")  | 1              | ""
        readFile(2026, 3, "example_8")  | 6              | ""
        readFile(2026, 3, "example_9")  | 6              | ""
        readFile(2026, 3, "example_10") | 5              | ""
        readFile(2026, 3, "example_11") | 196            | ""

        readFile(2026, 3)               | 906            | ""
    }

}
