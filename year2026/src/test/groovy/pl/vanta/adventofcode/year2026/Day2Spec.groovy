package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day2Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day2()
    }

    @Override
    Integer getRealAnswer1() {
        3926
    }

    @Override
    Integer getRealAnswer2() {
        6259
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 16]
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 32, suffix: '-part2'],
        ]
    }
}
