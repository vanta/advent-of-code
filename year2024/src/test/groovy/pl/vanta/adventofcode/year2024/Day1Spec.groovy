package pl.vanta.adventofcode.year2024

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day1Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day1()
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 11]
        ]
    }

    @Override
    Integer getRealAnswer1() {
        1223326
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 31]
        ]
    }

    @Override
    Integer getRealAnswer2() {
        21070419
    }
}
