package aock2021

import spock.lang.Ignore
import spock.lang.Specification

import static shared.InputsKt.readFile


class Year2021Day24Specification extends Specification {

    @Ignore("slow")
    def "partOne"() {
        when:
        final long result = new Year2021Day24(input).partOne()

        then:
        result == expectedResult

        where:
        input              || expectedResult | comment
        readFile(2021, 24) || 92967699949891 | ""
    }

    @Ignore("slow")
    def "partTwo"() {
        when:
        final long result = new Year2021Day24(input).partTwo()

        then:
        result == expectedResult

        where:
        input              || expectedResult | comment
        readFile(2021, 24) || 91411143612181 | ""
    }

    def "execute"() {
        when:
        final alu = new Year2021Day24(program).execute(inputs)

        then:
        alu.w == w
        alu.x == x
        alu.y == y
        alu.z == z

        where:
        program                         | inputs   || w | x  | y | z | comment
        // takes an input number, negates it, and stores it in x
        readFile(2021, 24, "example_1") | [7L]     || 0 | -7 | 0 | 0 | ""
        readFile(2021, 24, "example_1") | [-3L]    || 0 | 3  | 0 | 0 | ""
        readFile(2021, 24, "example_1") | [0L]     || 0 | 0  | 0 | 0 | ""

        // takes two input numbers, then sets z to 1 if the second input number is three times larger than the first input number, or sets z to 0 otherwise
        readFile(2021, 24, "example_2") | [3L, 9L] || 0 | 9  | 0 | 1 | ""
        readFile(2021, 24, "example_2") | [3L, 8L] || 0 | 8  | 0 | 0 | ""
        readFile(2021, 24, "example_2") | [9L, 9L] || 0 | 9  | 0 | 0 | ""

        // takes a non-negative integer as input, converts it into binary, and stores the lowest (1's) bit in z, the second-lowest (2's) bit in y, the third-lowest (4's) bit in x, and the fourth-lowest (8's) bit in w
        readFile(2021, 24, "example_3") | [13L]    || 1 | 1  | 0 | 1 | ""
        readFile(2021, 24, "example_3") | [6L]     || 0 | 1  | 1 | 0 | ""
        readFile(2021, 24, "example_3") | [8L]     || 1 | 0  | 0 | 0 | ""
        readFile(2021, 24, "example_3") | [15L]    || 1 | 1  | 1 | 1 | ""
    }

}
