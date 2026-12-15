package pl.vanta.adventofcode.year2024

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day4Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day4()
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 18]
        ]
    }

    @Override
    Integer getRealAnswer1() {
        2500
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 9]
        ]
    }

    @Override
    Integer getRealAnswer2() {
        1933
    }
}
