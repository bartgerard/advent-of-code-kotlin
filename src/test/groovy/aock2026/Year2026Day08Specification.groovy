package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day08Specification extends Specification {

    def "partOne"() {
        when:
        final String result = new Year2026Day08(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult     | comment
        readFile(2026, 8, "example_1") | "dceacbed"         | ""

        readFile(2026, 8)              | "kqrbhfpvqrpfkqrb" | ""
    }

    def "partTwo"() {
        when:
        final String result = new Year2026Day08(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          | expectedResult     | comment
        readFile(2026, 8, "example_1") | "edebcaac"         | ""

        readFile(2026, 8)              | "bhffprqvpbhqkfqv" | ""
    }

}
