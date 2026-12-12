package aock2026


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2026Day12Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2026Day12(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult  | comment
        readFile(2026, 12, "example_1") | 19472200        | ""

        readFile(2026, 12)              | 932095641549056 | ""
    }

}
