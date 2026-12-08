package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day4Spec extends BaseSpec2026 {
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
        1837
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
                [result: 16, suffix: '-part2'],
        ]
    }
}
