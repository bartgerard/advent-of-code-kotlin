package shared.algorithm.cycle

import spock.lang.Specification

class CycleSpecification extends Specification {

    def "detect cycle"() {
        when:
        final cycle = Cycle.detect(seed, next)

        then:
        cycle.start == expectedStart
        cycle.length == expectedLength

        where:
        seed | next                                         || expectedStart | expectedLength | comment
        0    | { it }                                       || 0             | 1              | "fixed point"
        0    | { (it + 1) % 3 }                             || 0             | 3              | "0 1 2 0"
        0    | { it < 2 ? it + 1 : (it == 4 ? 2 : it + 1) } || 2             | 3              | "0 1 (2 3 4) 2"
    }

    def "state after steps"() {
        given:
        // 0 1 (2 3 4) 2 3 4 ...
        final cycle = Cycle.detect(0, { it < 2 ? it + 1 : (it == 4 ? 2 : it + 1) })

        when:
        final result = cycle.get(steps)

        then:
        result == expectedResult

        where:
        steps          || expectedResult | comment
        0L             || 0              | "seed"
        1L             || 1              | "before the cycle"
        2L             || 2              | "start of the cycle"
        4L             || 4              | ""
        5L             || 2              | "wraps around"
        1_000_000_000L || 4              | "(1_000_000_000 - 2) % 3 == 2"
    }

}
