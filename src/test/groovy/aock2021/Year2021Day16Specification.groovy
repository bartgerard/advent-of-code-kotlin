package aock2021


import spock.lang.Specification

import static shared.InputsKt.readFile

class Year2021Day16Specification extends Specification {

    def "partOne"() {
        when:
        final long result = new Year2021Day16(input).partOne()

        then:
        result == expectedResult

        where:
        input                            || expectedResult | comment
        "D2FE28"                         || 6              | ""
        "EE00D40C823060"                 || 14             | ""
        "8A004A801A8002F478"             || 16             | ""
        "620080001611562C8802118E34"     || 12             | ""
        "C0015000016115A2E0802F182340"   || 23             | ""
        "A0016C880162017C3686B18A3D4780" || 31             | ""

        readFile(2021, 16)               || 945            | ""
    }

    def "partTwo"() {
        when:
        final long result = new Year2021Day16(input).partTwo()

        then:
        result == expectedResult

        where:
        input                        || expectedResult | comment
        "C200B40A82"                 || 3              | "sum"
        "04005AC33890"               || 54             | "product"
        "880086C3E88112"             || 7              | "minimum"
        "CE00C43D881120"             || 9              | "maximum"
        "D8005AC2A8F0"               || 1              | "less than"
        "F600BC2D8F"                 || 0              | "greater than"
        "9C005AC2F8F0"               || 0              | "equal to"
        "9C0141080250320F1802104A08" || 1              | "1 + 3 = 2 * 2"

        readFile(2021, 16)           || 10637009915279 | ""
    }

}
