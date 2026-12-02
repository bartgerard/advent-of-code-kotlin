package aock2022


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2022Day25Specification extends Specification {

    def "fromSnafu"() {
        when:
        final long result = Year2022Day25.fromSnafu(snafu)

        then:
        result == expectedResult

        where:
        snafu           | expectedResult
        "1"             | 1L
        "2"             | 2L
        "1="            | 3L
        "1-"            | 4L
        "10"            | 5L
        "11"            | 6L
        "12"            | 7L
        "2="            | 8L
        "2-"            | 9L
        "20"            | 10L
        "1=0"           | 15L
        "1-0"           | 20L
        "2=-01"         | 976L
        "1=11-2"        | 2022L
        "1-0---0"       | 12345L
        "1121-1110-1=0" | 314159265L
        "1=-0-2"        | 1747L
        "12111"         | 906L
        "2=0="          | 198L
        "21"            | 11L
        "2=01"          | 201L
        "111"           | 31L
        "20012"         | 1257L
        "112"           | 32L
        "1=-1="         | 353L
        "1-12"          | 107L
        "122"           | 37L
        "2=-1=0"        | 4890L
    }

    def "toSnafu"() {
        when:
        final String result = Year2022Day25.toSnafu(decimal)

        then:
        result == expectedResult

        where:
        decimal    | expectedResult
        1L         | "1"
        2L         | "2"
        3L         | "1="
        4L         | "1-"
        5L         | "10"
        6L         | "11"
        7L         | "12"
        8L         | "2="
        9L         | "2-"
        10L        | "20"
        15L        | "1=0"
        20L        | "1-0"
        976L       | "2=-01"
        2022L      | "1=11-2"
        12345L     | "1-0---0"
        314159265L | "1121-1110-1=0"
        1747L      | "1=-0-2"
        906L       | "12111"
        198L       | "2=0="
        11L        | "21"
        201L       | "2=01"
        31L        | "111"
        1257L      | "20012"
        32L        | "112"
        353L       | "1=-1="
        107L       | "1-12"
        37L        | "122"
        4890L      | "2=-1=0"
    }

    def "partOne"() {
        when:
        final String result = new Year2022Day25(input).partOne()

        then:
        result == expectedResult

        where:
        input                           | expectedResult         | comment
        readFile(2022, 25, "example_1") | "2=-1=0"               | ""

        readFile(2022, 25)              | "20=212=1-12=200=00-1" | ""
    }

}
