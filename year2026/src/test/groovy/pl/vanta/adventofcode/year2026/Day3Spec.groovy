package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day3Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day3()
    }

    @Override
    Integer getRealAnswer1() {
        318
    }

    @Override
    Integer getRealAnswer2() {
        1284
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 30, suffix: '-thirty'],
                [result: 5, suffix: '-five'],
                [result: 2, suffix: '-two-1'],
                [result: 2, suffix: '-two-2'],
                [result: 2, suffix: '-two-3'],
                [result: 2, suffix: '-two-4'],
                [result: 1, suffix: '-one-1'],
                [result: 1, suffix: '-one-2'],
                [result: 1, suffix: '-one-3'],
                [result: 1, suffix: '-one-4'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 1, suffix: '-part2-one-1'],
                [result: 1, suffix: '-part2-one-2'],
                [result: 1, suffix: '-part2-one-3'],
                [result: 1, suffix: '-part2-one-4'],
                [result: 5, suffix: '-part2-five'],
                [result: 6, suffix: '-part2-six-1'],
                [result: 6, suffix: '-part2-six-2'],
                [result: 196, suffix: '-part2-196'],
        ]
    }
}
