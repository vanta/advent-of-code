package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day9Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day9()
    }

    @Override
    Object getRealAnswer1() {
        -1
    }

    @Override
    Object getRealAnswer2() {
        -1
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 290521],
                [result: 50104, suffix: '-tiny'],
                [result: 50104, suffix: '-tiny-empty'],
                [result: 1853455, suffix: '-large'],
                [result: 13, suffix: '-top-left'],
                [result: 26338, suffix: '-bottom-right'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: -1],
        ]
    }
}
