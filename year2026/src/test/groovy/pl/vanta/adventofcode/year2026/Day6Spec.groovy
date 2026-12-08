package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day6Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day6()
    }

    @Override
    Integer getRealAnswer1() {
        1315
    }

    @Override
    Integer getRealAnswer2() {
        11
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 6],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: -1],
        ]
    }
}
