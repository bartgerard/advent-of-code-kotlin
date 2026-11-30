package aock2018


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2018Day07Specification extends Specification {

    def "partOne"() {
        when:
        final String result = new Year2018Day07(input).partOne()

        then:
        result == expectedResult

        where:
        input                          | expectedResult               | comment
        readFile(2018, 7, "example_1") | "CABDFE"                     | ""

        readFile(2018, 7)              | "EPWCFXKISTZVJHDGNABLQYMORU" | ""
    }

    def "partTwo"() {
        when:
        final int result = new Year2018Day07(input).partTwo(workers, baseDuration)

        then:
        result == expectedResult

        where:
        input                          | workers | baseDuration | expectedResult | comment
        readFile(2018, 7, "example_1") | 2       | 0            | 15             | ""

        readFile(2018, 7)              | 5       | 60           | 952            | ""
    }

}
