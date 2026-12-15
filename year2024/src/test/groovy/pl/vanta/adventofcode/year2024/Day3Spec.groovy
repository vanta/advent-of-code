package pl.vanta.adventofcode.year2024

import pl.vanta.adventofcode.BaseSpec2024
import pl.vanta.adventofcode.ParserSolver

class Day3Spec extends BaseSpec2024 {
    @Override
    ParserSolver getParserSolver() {
        new Day3()
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 161]
        ]
    }

    @Override
    Integer getRealAnswer1() {
        174103751
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 48]
        ]
    }

    @Override
    Integer getRealAnswer2() {
        100411201
    }
}
