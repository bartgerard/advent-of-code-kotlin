package templates


import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile

@Ignore("template")
class Year202xDay1xSpecification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year202xDay1x(input).partOne()

        then:
        result == expectedResult

        where:
        input                          || expectedResult | comment
        readFile(2026, 0, "example_1") || 0              | ""

        readFile(2026, 0)              || 0              | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year202xDay1x(input).partTwo()

        then:
        result == expectedResult

        where:
        input                          || expectedResult | comment
        readFile(2026, 0, "example_1") || 0              | ""

        readFile(2026, 0)              || 0              | ""
    }

}
