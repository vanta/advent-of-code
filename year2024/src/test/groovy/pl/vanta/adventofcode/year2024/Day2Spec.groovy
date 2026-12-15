package pl.vanta.adventofcode.year2024

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day2Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day2()
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 2]
        ]
    }

    @Override
    Integer getRealAnswer1() {
        334
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 4]
        ]
    }

    @Override
    Integer getRealAnswer2() {
        400
    }
}
