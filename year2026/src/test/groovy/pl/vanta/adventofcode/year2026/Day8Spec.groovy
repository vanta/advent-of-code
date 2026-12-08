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
        'tpnvcjwbjtbvcjtp'
    }

    @Override
    Object getRealAnswer2() {
        'bbb'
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
