package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day02Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day02(input).partOne()

        then:
        result == expectedResult

        where:
        input             | expectedResult | comment
        "roygbv"          | 11             | ""
        "vbgyor"          | 30             | ""
        "vvvvvv"          | 35             | ""
        "obbvb"           | 16             | ""

        readFile(2026, 2) | 3411           | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2026Day02(input).partTwo()

        then:
        result == expectedResult

        where:
        input                | expectedResult | comment
        "rybryb"             | 32             | "rrbbyy"
        "vrvbvg"             | 33             | ""
        "groovyyoyo"         | 55             | ""
        "roygbvroygbvroygbv" | 103            | ""

        readFile(2026, 2)    | 5623           | ""
    }

}
