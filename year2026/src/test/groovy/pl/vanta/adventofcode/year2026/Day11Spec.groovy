package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day11Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day11()
    }

    @Override
    Object getRealAnswer1() {
        11308179
    }

    @Override
    Object getRealAnswer2() {
        195379483428990
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 3545],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 40],
        ]
    }
}
