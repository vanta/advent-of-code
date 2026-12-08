package pl.vanta.adventofcode.year2026

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.Location
import pl.vanta.adventofcode.ParserSolver

class Day8Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day8()
    }

    @Override
    Object getRealAnswer1() {
        new Location(19350, 11895)
    }

    @Override
    Object getRealAnswer2() {
        new Location(12949, 12233)
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 'dceacbed'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 'aaa'],
        ]
    }
}
