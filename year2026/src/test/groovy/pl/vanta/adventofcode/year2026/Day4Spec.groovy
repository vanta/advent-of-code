package pl.vanta.adventofcode.year2026

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day4Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day4()
    }

    @Override
    Integer getRealAnswer1() {
        8221
    }

    @Override
    Integer getRealAnswer2() {
        1
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 16],
                [result: 9, suffix: '-line1'],
                [result: 2, suffix: '-line2'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 1, suffix: '-part2-one-1'],
        ]
    }
}
