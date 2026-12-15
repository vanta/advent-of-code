package pl.vanta.adventofcode.year2025

import pl.vanta.adventofcode.BaseSpec2025
import pl.vanta.adventofcode.ParserSolver

class Day8Spec extends BaseSpec2025 {
    @Override
    ParserSolver getParserSolver() {
        new Day8()
    }

    @Override
    Long getRealAnswer1() {
        57970
    }

    @Override
    Long getRealAnswer2() {
        8520040659
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 40]
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 25272],
        ]
    }
}
