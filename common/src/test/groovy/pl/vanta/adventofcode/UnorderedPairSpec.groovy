package pl.vanta.adventofcode

import spock.lang.Specification

class UnorderedPairSpec extends Specification {
    def 'should be equal regardless of order'() {
        expect:
        UnorderedPair.of('A', 'B') == UnorderedPair.of('B', 'A')
        UnorderedPair.of('A', 'B').hashCode() == UnorderedPair.of('B', 'A').hashCode()
        UnorderedPair.of('A', 'A') == UnorderedPair.of('A', 'A')
    }

    def 'should not be equal to a pair with other elements'() {
        expect:
        UnorderedPair.of('A', 'B') != UnorderedPair.of('A', 'C')
        UnorderedPair.of('A', 'A') != UnorderedPair.of('A', 'B')
        UnorderedPair.of('A', 'B') != 'AB'
    }

    def 'should work as a set element and map key'() {
        expect:
        [UnorderedPair.of(1, 2), UnorderedPair.of(2, 1), UnorderedPair.of(2, 3)].toSet().size() == 2
        [(UnorderedPair.of('X', 'Y')): 1].get(UnorderedPair.of('Y', 'X')) == 1
    }

    def 'should hold elements that are not comparable'() {
        given:
        def a = new Location(1, 2)
        def b = new Location(3, 4)

        expect:
        [UnorderedPair.of(a, b), UnorderedPair.of(b, a)].toSet() == [UnorderedPair.of(a, b)].toSet()
    }

    def 'should reject null elements'() {
        when:
        UnorderedPair.of(null, 'B')

        then:
        thrown(NullPointerException)
    }
}
