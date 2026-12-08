package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

class Day8Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day8()
    }


    @Override
    Object getRealAnswer1() {
        'tpnvcjwbjtbvcjtp'
    }

    @Override
    Object getRealAnswer2() {
        'xxx'
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 'dceacbed'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 'edebcaac'],
        ]
    }
}
