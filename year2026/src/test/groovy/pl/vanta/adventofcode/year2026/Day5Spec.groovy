package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day5Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day5()
    }

    @Override
    Integer getRealAnswer1() {
        14373
    }

    @Override
    Integer getRealAnswer2() {
        41386628
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 4268],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 35332647],
        ]
    }
}
