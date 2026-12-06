package pl.vanta.adventofcode.year2023


import pl.vanta.adventofcode.BaseSpec2023
import pl.vanta.adventofcode.ParserSolver

class Day11Spec extends BaseSpec2023 {
    @Override
    ParserSolver getParserSolver() {
        new Day11(2)
    }

    @Override
    ParserSolver getParserSolverPart2() {
        new Day11(1000000)
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 374],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 1030, solver: new Day11(10)],
                [result: 8410, solver: new Day11(100)],
        ]
    }

    @Override
    Integer getRealAnswer1() {
        10033566
    }

    @Override
    Long getRealAnswer2() {
        560822911938
    }
}
