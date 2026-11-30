package aock2018


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2018Day05Specification extends Specification {

    def "partOne"() {
        when:
        final int result = new Year2018Day05(input).partOne()

        then:
        result == expectedResult

        where:
        input              | expectedResult | comment
        "dabAcCaCBAcCcaDA" | 10             | ""

        readFile(2018, 5)  | 9386           | ""
    }

    def "partTwo"() {
        when:
        final int result = new Year2018Day05(input).partTwo()

        then:
        result == expectedResult

        where:
        input              | expectedResult | comment
        "dabAcCaCBAcCcaDA" | 4              | ""

        readFile(2018, 5)  | 4876           | ""
    }

}
