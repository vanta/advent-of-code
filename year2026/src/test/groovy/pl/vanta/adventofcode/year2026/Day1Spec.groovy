package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day1Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day1()
    }

    @Override
    Integer getRealAnswer1() {
        134626765
    }

    @Override
    Integer getRealAnswer2() {
        220355787
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 186276]
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 193050],
        ]
    }
}
