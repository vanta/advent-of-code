package pl.vanta.adventofcode.year2024

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day5Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day5()
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 143]
        ]
    }

    @Override
    Integer getRealAnswer1() {
        4957
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 123]
        ]
    }

    @Override
    Integer getRealAnswer2() {
        6938
    }
}
