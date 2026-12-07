package pl.vanta.adventofcode.year2026

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.Location
import pl.vanta.adventofcode.ParserSolver
import pl.vanta.adventofcode.UnorderedPair

class Day7Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day7()
    }

    @Override
    Location getRealAnswer1() {
        new Location(19350,11895)
    }

    @Override
    Location getRealAnswer2() {
        new Location(0, 0)
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: new Location(10185, 13797)],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: -1],
        ]
    }

    boolean skipExamplePart2() {
        true
    }

    def 'should BetweenLocation bi bidirectional'() {
        expect:
        new Day7.BetweenLocation(UnorderedPair.of('A', 'B')) ==
                new Day7.BetweenLocation(UnorderedPair.of('B', 'A'))
    }
}
