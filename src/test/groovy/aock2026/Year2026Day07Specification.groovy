package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day07Specification extends Specification {

    def "partOne"() {
        when:
        final String result = new Year2026Day07(input).partOne("SHOVEL")

        then:
        result == expectedResult

        where:
        input                          | expectedResult | comment
        readFile(2026, 7, "example_1") | "10185,13797"  | ""

        readFile(2026, 7)              | "13048,18671"  | ""
    }

    def "partTwo"() {
        when:
        final String result = new Year2026Day07(input).partTwo()

        then:
        result == expectedResult

        where:
        input             | expectedResult | comment
        readFile(2026, 7) | ""             | ""
    }

}
